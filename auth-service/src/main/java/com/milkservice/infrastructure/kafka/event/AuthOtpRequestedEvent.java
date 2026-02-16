package com.milkservice.infrastructure.kafka.event;

import java.time.Instant;

public record AuthOtpRequestedEvent(
        String email,
        String otp,
        Instant expiresAt
) {}
