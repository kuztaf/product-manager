package com.example.webfluxapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/demo")
public class DemoController {

    @GetMapping("/hello")
    public Mono<Map<String, Object>> hello() {
        return Mono.just(Map.of(
            "message", "¡Hola desde WebFlux!",
            "timestamp", LocalDateTime.now(),
            "framework", "Spring WebFlux",
            "reactive", true
        ));
    }

    @GetMapping("/stream")
    public Flux<Map<String, Object>> stream() {
        return Flux.interval(Duration.ofSeconds(1))
                .take(5)
                .map(i -> Map.of(
                    "counter", i,
                    "message", "Evento #" + i,
                    "timestamp", LocalDateTime.now()
                ));
    }

    @GetMapping("/status")
    public Mono<Map<String, Object>> status() {
        return Mono.just(Map.of(
            "status", "OK",
            "service", "WebFlux Reactive API",
            "version", "1.0.0",
            "uptime", "Running"
        ));
    }
}
