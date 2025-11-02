package org.example.orders.api.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.orders.api.dto.OrderRequest;
import org.example.orders.domain.OrderEvent;
import org.example.orders.kafka.TopicsProperties;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
class OrderController {
    private final KafkaTemplate<String, OrderEvent> template;
    private final TopicsProperties topics;

    @PostMapping
    ResponseEntity<Void> ingest(@Valid @RequestBody OrderRequest req) {
        var event = OrderEvent.from(req); // adds messageId, receivedAt
        var key = req.shipmentNumber();
        // publish to both topics to decouple processing
        template.send(topics.getOrdersRaw(), key, event);
        template.send(topics.getOrdersToEmail(), key, event);
        return ResponseEntity.accepted().build(); // never blocks
    }
}
