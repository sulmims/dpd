package org.example.orders.domain;
import org.example.orders.api.dto.OrderRequest;

import java.time.Instant;
import java.util.UUID;

public class OrderEvent {

    private UUID messageId;
    private Instant receivedAt;

    private String shipmentNumber;
    private String receiverEmail;
    private String receiverCountryCode;
    private String senderCountryCode;
    private int statusCode;

    public OrderEvent() {
        // empty constructor for deserialization
    }

    public OrderEvent(UUID messageId, Instant receivedAt,
                      String shipmentNumber, String receiverEmail,
                      String receiverCountryCode, String senderCountryCode,
                      int statusCode) {
        this.messageId = messageId;
        this.receivedAt = receivedAt;
        this.shipmentNumber = shipmentNumber;
        this.receiverEmail = receiverEmail;
        this.receiverCountryCode = receiverCountryCode;
        this.senderCountryCode = senderCountryCode;
        this.statusCode = statusCode;
    }

    // -------- static factory --------
    public static OrderEvent from(OrderRequest request) {
        return new OrderEvent(
                UUID.randomUUID(),
                Instant.now(),
                request.shipmentNumber(),
                request.receiverEmail(),
                request.receiverCountryCode(),
                request.senderCountryCode(),
                request.statusCode()
        );
    }

    // -------- getters & setters --------
    public UUID getMessageId() { return messageId; }
    public void setMessageId(UUID messageId) { this.messageId = messageId; }

    public Instant getReceivedAt() { return receivedAt; }
    public void setReceivedAt(Instant receivedAt) { this.receivedAt = receivedAt; }

    public String getShipmentNumber() { return shipmentNumber; }
    public void setShipmentNumber(String shipmentNumber) { this.shipmentNumber = shipmentNumber; }

    public String getReceiverEmail() { return receiverEmail; }
    public void setReceiverEmail(String receiverEmail) { this.receiverEmail = receiverEmail; }

    public String getReceiverCountryCode() { return receiverCountryCode; }
    public void setReceiverCountryCode(String receiverCountryCode) { this.receiverCountryCode = receiverCountryCode; }

    public String getSenderCountryCode() { return senderCountryCode; }
    public void setSenderCountryCode(String senderCountryCode) { this.senderCountryCode = senderCountryCode; }

    public int getStatusCode() { return statusCode; }
    public void setStatusCode(int statusCode) { this.statusCode = statusCode; }

    @Override
    public String toString() {
        return "OrderEvent{" +
                "messageId=" + messageId +
                ", shipmentNumber='" + shipmentNumber + '\'' +
                ", receiverEmail='" + receiverEmail + '\'' +
                ", statusCode=" + statusCode +
                '}';
    }
}
