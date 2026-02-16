package com.milkservice.infrastructure.kafka.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@ConfigurationProperties(prefix = "topics")
public class KafkaTopicProperties {
    private String otpRequested;
    private String userAuthenticated;
}
