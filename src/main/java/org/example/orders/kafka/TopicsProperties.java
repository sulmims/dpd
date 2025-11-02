package org.example.orders.kafka;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Holds Kafka topic names, injected from application.yml.
 * Example YAML:
 * topics:
 *   orders-raw: orders.raw
 *   orders-to-email: orders.toEmail
 *   dlt: orders.dlt
 */
@Configuration
@ConfigurationProperties(prefix = "topics")
public class TopicsProperties {

    private String ordersRaw;
    private String ordersToEmail;
    private String dlt;

    public String getOrdersRaw() {
        return ordersRaw;
    }

    public void setOrdersRaw(String ordersRaw) {
        this.ordersRaw = ordersRaw;
    }

    public String getOrdersToEmail() {
        return ordersToEmail;
    }

    public void setOrdersToEmail(String ordersToEmail) {
        this.ordersToEmail = ordersToEmail;
    }

    public String getDlt() {
        return dlt;
    }

    public void setDlt(String dlt) {
        this.dlt = dlt;
    }
}
