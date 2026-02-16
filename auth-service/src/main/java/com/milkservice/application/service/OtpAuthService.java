package com.milkservice.application.service;


import java.time.Instant;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.milkservice.adapter.rest.exception.InvalidOtpException;
import com.milkservice.adapter.rest.exception.OtpExpiredException;
import com.milkservice.adapter.rest.exception.OtpNotFoundException;
import com.milkservice.application.usecase.SendOtpUseCase;
import com.milkservice.application.usecase.VerifyOtpUseCase;
import com.milkservice.domain.model.OtpToken;
import com.milkservice.domain.model.Role;
import com.milkservice.domain.model.User;
import com.milkservice.domain.repository.OtpTokenRepository;
import com.milkservice.domain.repository.UserRepository;
import com.milkservice.infrastructure.kafka.AuthEventProducer;
import com.milkservice.infrastructure.kafka.event.AuthOtpRequestedEvent;
import com.milkservice.infrastructure.kafka.event.AuthUserAuthenticatedEvent;
import com.milkservice.infrastructure.security.JwtUtil;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Service
@Slf4j
public class OtpAuthService implements SendOtpUseCase, VerifyOtpUseCase {

    private final UserRepository userRepository;
    private final OtpTokenRepository otpRepository;
    private final JwtUtil jwtUtil;
    private final AuthEventProducer eventProducer;

    @Override
    public void sendOtp(String email) {

        String otp = String.valueOf((int) (Math.random() * 900000) + 100000);
        Instant expiry = Instant.now().plusSeconds(300);

        otpRepository.deleteByEmail(email);
        otpRepository.save(OtpToken.builder()
                .email(email)
                .otp(otp)
                .expiresAt(expiry)
                .build());

        log.info("OTP generated and saved for email={}", email);

        // 🔔 Kafka Event
        eventProducer.publishOtpRequested(
                new AuthOtpRequestedEvent(email, otp, expiry)
        );
    }

    @Override
    public String verifyOtp(String email, String otp) {

        log.info("OTP verification started for email={}", email);

        OtpToken token = otpRepository.findByEmail(email)
                .orElseThrow(() -> new OtpNotFoundException("OTP not found"));

        if (token.getExpiresAt().isBefore(Instant.now())) {
            throw new OtpExpiredException("OTP expired");
        }

        if (!token.getOtp().equals(otp)) {
            throw new InvalidOtpException("Invalid OTP");
        }

        otpRepository.deleteByEmail(email);

        User user = userRepository.findByEmail(email)
                .orElseGet(() -> userRepository.save(
                        User.builder()
                                .email(email)
                                .roles(Set.of(Role.USER))
                                .build()
                ));

        String jwt = jwtUtil.generateToken(user.getEmail(), user.getRoles());

        eventProducer.publishUserAuthenticated(
                new AuthUserAuthenticatedEvent(
                        user.getEmail(),
                        user.getRoles()
                            .stream()
                            .map(Enum::name)
                            .toList(),
                        Instant.now()
                )
        );


        log.info("JWT generated successfully for email={}", email);

        return jwt;
    }
}
