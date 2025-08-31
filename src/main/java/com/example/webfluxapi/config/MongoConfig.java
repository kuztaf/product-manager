package com.example.webfluxapi.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.repository.config.EnableReactiveMongoRepositories;

@Configuration
@ConditionalOnProperty(name = "app.mongodb.enabled", havingValue = "true")
@EnableReactiveMongoRepositories(basePackages = "com.example.webfluxapi.repository")
public class MongoConfig {
}
