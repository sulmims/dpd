package org.example.orders.domain.entity;

import jakarta.persistence.*;
import org.example.orders.domain.OrderEvent;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "order_events")
public class OrderEventEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "message_id", nullable = false, unique = true, updatable = false)
    private UUID messageId;

    @Column(name = "received_at", nullable = false, updatable = false)
    private Instant receivedAt;

    @Column(name = "shipment_number", nullable = false)
    private String shipmentNumber;

    @Column(name = "receiver_email", nullable = false)
    private String receiverEmail;

    @Column(name = "receiver_country_code", length = 2, nullable = false)
    private String receiverCountryCode;

    @Column(name = "sender_country_code", length = 2, nullable = false)
    private String senderCountryCode;

    @Column(name = "status_code", nullable = false)
    private int statusCode;

    protected OrderEventEntity() {
        // JPA requires a no-args constructor
    }

    public OrderEventEntity(UUID messageId,
                            Instant receivedAt,
                            String shipmentNumber,
                            String receiverEmail,
                            String receiverCountryCode,
                            String senderCountryCode,
                            int statusCode) {
        this.messageId = messageId;
        this.receivedAt = receivedAt;
        this.shipmentNumber = shipmentNumber;
        this.receiverEmail = receiverEmail;
        this.receiverCountryCode = receiverCountryCode;
        this.senderCountryCode = senderCountryCode;
        this.statusCode = statusCode;
    }

    // --- Factory method for convenience ---
    public static OrderEventEntity from(OrderEvent event) {
        return new OrderEventEntity(
                event.getMessageId(),
                event.getReceivedAt(),
                event.getShipmentNumber(),
                event.getReceiverEmail(),
                event.getReceiverCountryCode(),
                event.getSenderCountryCode(),
                event.getStatusCode()
        );
    }

    // --- Getters (setters usually not needed except for JPA) ---
    public Long getId() {
        return id;
    }

    public UUID getMessageId() {
        return messageId;
    }

    public Instant getReceivedAt() {
        return receivedAt;
    }

    public String getShipmentNumber() {
        return shipmentNumber;
    }

    public String getReceiverEmail() {
        return receiverEmail;
    }

    public String getReceiverCountryCode() {
        return receiverCountryCode;
    }

    public String getSenderCountryCode() {
        return senderCountryCode;
    }

    public int getStatusCode() {
        return statusCode;
    }
}
