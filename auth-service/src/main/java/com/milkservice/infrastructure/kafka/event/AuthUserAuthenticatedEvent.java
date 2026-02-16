package com.milkservice.infrastructure.kafka.event;

import java.time.Instant;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AuthUserAuthenticatedEvent {

    private String email;
    private List<String> roles;
    private Instant occurredAt;
}