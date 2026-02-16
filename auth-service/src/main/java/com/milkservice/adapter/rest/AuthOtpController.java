package com.milkservice.adapter.rest;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.milkservice.adapter.rest.model.SendRequest;
import com.milkservice.adapter.rest.model.VerifyRequest;
import com.milkservice.application.usecase.SendOtpUseCase;
import com.milkservice.application.usecase.VerifyOtpUseCase;

@RestController
@RequestMapping("/auth/otp")
public class AuthOtpController {

	private final SendOtpUseCase sendOtp;
	private final VerifyOtpUseCase verifyOtp;

	public AuthOtpController(SendOtpUseCase sendOtp, VerifyOtpUseCase verifyOtp) {
		this.sendOtp = sendOtp;
		this.verifyOtp = verifyOtp;
	}

	@PostMapping("/send")
	public ResponseEntity<?> send(@RequestBody SendRequest request) {
		sendOtp.sendOtp(request.email());
		return ResponseEntity.ok(Map.of("message", "OTP sent"));
	}

	@PostMapping("/verify")
	public ResponseEntity<Map<String, String>> verify(@RequestBody VerifyRequest request) {
		String token = verifyOtp.verifyOtp(request.email(), request.otp());
		return ResponseEntity.ok(Map.of("accessToken", token));
	}

}

	
