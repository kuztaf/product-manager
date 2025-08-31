package com.example.webfluxapi.config;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MetricsConfig {

    @Bean
    public Counter productCreatedCounter(MeterRegistry meterRegistry) {
        return Counter.builder("products.created.total")
                .description("Total number of products created")
                .register(meterRegistry);
    }

    @Bean
    public Timer productCreationTimer(MeterRegistry meterRegistry) {
        return Timer.builder("products.creation.duration")
                .description("Time taken to create a product")
                .register(meterRegistry);
    }

    @Bean
    public Counter productSearchCounter(MeterRegistry meterRegistry) {
        return Counter.builder("products.search.total")
                .description("Total number of product searches")
                .register(meterRegistry);
    }
}
