package com.example.webfluxapi.repository;

import com.example.webfluxapi.model.Product;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
@ConditionalOnProperty(name = "app.mongodb.enabled", havingValue = "true")
public interface ProductRepository extends ReactiveMongoRepository<Product, String> {
    
    Flux<Product> findByCategory(String category);
    
    Flux<Product> findByNameContainingIgnoreCase(String name);
    
    Flux<Product> findByActiveTrue();
    
    Flux<Product> findByCategoryAndActiveTrue(String category);
}
