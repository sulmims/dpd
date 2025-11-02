package org.example.orders.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.orders.domain.OrderEvent;
import org.example.orders.domain.entity.OrderEventEntity;
import org.example.orders.domain.repository.OrderEventRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Component
@RequiredArgsConstructor
public class DbLogger {

    private final OrderEventRepository repository;

    /**
     * Consumes OrderEvent messages from the "orders.raw" topic and persists them.
     * Idempotency is ensured via a UNIQUE constraint on messageId and an existence check.
     *
     * Concurrency is configurable via `dbLogger.concurrency` property (defaults to 2).
     * The listener container factory is defined in KafkaConfig.
     */
    @KafkaListener(
            topics = "${topics.orders-raw}",
            groupId = "orders-db-logger",
            containerFactory = "kafkaListenerContainerFactory",
            concurrency = "${dbLogger.concurrency:2}"
    )
    @Transactional
    public void onMessage(OrderEvent event) {
        try {
            if (!repository.existsByMessageId(event.getMessageId())) {
                repository.save(OrderEventEntity.from(event));
                log.info("Persisted OrderEvent messageId={}, shipment={}",
                        event.getMessageId(), event.getShipmentNumber());
            } else {
                log.info("Duplicate messageId={} detected, skipping", event.getMessageId());
            }
        } catch (Exception ex) {
            // Let the exception bubble so the container can apply its error handler / DLT routing.
            log.error("Failed to persist messageId={} (shipment={})",
                    event.getMessageId(), event.getShipmentNumber(), ex);
            throw ex;
        }
    }
}
