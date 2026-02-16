package com.milkservice.infrastructure.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.milkservice.infrastructure.kafka.event.AuthOtpRequestedEvent;
import com.milkservice.infrastructure.kafka.event.AuthUserAuthenticatedEvent;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class AuthEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishOtpRequested(AuthOtpRequestedEvent event) {
        kafkaTemplate.send("auth.otp.requested", event.email(), event);
        log.info("Kafka event published: auth.otp.requested for email={}", event.email());
    }

    public void publishUserAuthenticated(AuthUserAuthenticatedEvent event) {
        kafkaTemplate.send("auth.user.authenticated", event.getEmail(), event);
        log.info("Kafka event published: auth.user.authenticated for email={}", event.getEmail());
    }
}
