package org.example.orders.config;

import io.github.resilience4j.bulkhead.Bulkhead;
import io.github.resilience4j.bulkhead.BulkheadRegistry;
import io.github.resilience4j.ratelimiter.RateLimiter;
import io.github.resilience4j.ratelimiter.RateLimiterRegistry;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ResilienceConfig {

    @Bean
    public RateLimiter emailRateLimiter(RateLimiterRegistry rateLimiterRegistry) {
        // The name "email" must match the instance name in application.yaml
        return rateLimiterRegistry.rateLimiter("email");
    }

    @Bean
    public Bulkhead emailBulkhead(BulkheadRegistry bulkheadRegistry) {
        // The name "email" must match the instance name in application.yaml
        return bulkheadRegistry.bulkhead("email");
    }
}
