package org.example.orders.email;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.orders.domain.OrderEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Mock email sender — does NOT send any real emails.
 * It simply logs the message and (optionally) sleeps to emulate provider latency.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class MockEmailClient {

    /**
     * Optional artificial latency in milliseconds to simulate an external email provider.
     * Configure via: email.mock.latency-ms (default 0 = no delay)
     */
    @Value("${email.mock.latency-ms:0}")
    private long artificialLatencyMs;

    public void send(OrderEvent event) {
        // Emulate provider latency if configured
        if (artificialLatencyMs > 0) {
            try {
                Thread.sleep(artificialLatencyMs);
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
            }
        }

        // Log a "sent" email (subject/body kept simple on purpose)
        log.info(
                "MOCK EMAIL SENT | to={} | shipment={} | status={} | senderCountry={} | receiverCountry={} | messageId={}",
                event.getReceiverEmail(),
                event.getShipmentNumber(),
                event.getStatusCode(),
                event.getSenderCountryCode(),
                event.getReceiverCountryCode(),
                event.getMessageId()
        );
    }
}
