package org.example.orders.domain.repository;

import org.example.orders.domain.entity.OrderEventEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface OrderEventRepository extends JpaRepository<OrderEventEntity, Long> {

    /**
     * Checks if an event with the given messageId already exists.
     * Useful for idempotency (avoid saving duplicates when Kafka retries).
     */
    boolean existsByMessageId(UUID messageId);
}
