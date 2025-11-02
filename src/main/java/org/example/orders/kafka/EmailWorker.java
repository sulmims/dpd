package org.example.orders.kafka;

import io.github.resilience4j.bulkhead.Bulkhead;
import io.github.resilience4j.decorators.Decorators;
import io.github.resilience4j.ratelimiter.RateLimiter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.orders.domain.OrderEvent;
import org.example.orders.email.MockEmailClient;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

/**
 * Consumes OrderEvent messages and "sends" mocked emails.
 * Throughput is controlled by Resilience4j RateLimiter + Bulkhead.
 * On failure, the event is forwarded to the DLT topic.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class EmailWorker {

    private final MockEmailClient emailClient;
    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;
    private final TopicsProperties topics;

    // Provided as beans in your Resilience config (names "email" below are examples)
    private final RateLimiter emailRateLimiter;
    private final Bulkhead emailBulkhead;

    /**
     * Listener method invoked by Spring Kafka when records arrive on the topic.
     */
    @KafkaListener(
            topics = "${topics.orders-to-email}",
            groupId = "orders-email-worker",
            containerFactory = "kafkaListenerContainerFactory",
            concurrency = "${emailWorker.concurrency:2}"
    )
    public void onMessage(OrderEvent event) {
        // Build a decorated runnable with Bulkhead + RateLimiter
        Runnable decorated = Decorators.ofRunnable(() -> emailClient.send(event))
                .withBulkhead(emailBulkhead)
                .withRateLimiter(emailRateLimiter)
                .decorate();

        try {
            decorated.run();
            log.debug("MOCK email sent for shipment={}, messageId={}",
                    event.getShipmentNumber(), event.getMessageId());
        } catch (Exception ex) {
            log.warn("Email send failed for shipment={}, messageId={}, routing to DLT",
                    event.getShipmentNumber(), event.getMessageId(), ex);
            // Use shipmentNumber as the partitioning key to keep per-shipment ordering on DLT
            kafkaTemplate.send(topics.getDlt(), event.getShipmentNumber(), event);
            // Swallow the exception so the record is considered handled (avoids endless retries).
            // If you prefer retries via the container's error handler, rethrow instead.
        }
    }
}
