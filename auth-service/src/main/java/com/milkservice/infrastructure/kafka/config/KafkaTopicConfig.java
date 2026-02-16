package com.milkservice.infrastructure.kafka.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic otpRequestedTopic(KafkaTopicProperties props) {
        return new NewTopic(props.getOtpRequested(), 3, (short) 1);
    }

    @Bean
    public NewTopic userAuthenticatedTopic(KafkaTopicProperties props) {
        return new NewTopic(props.getUserAuthenticated(), 3, (short) 1);
    }
}

