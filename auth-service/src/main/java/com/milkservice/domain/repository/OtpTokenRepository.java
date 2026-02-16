package com.milkservice.domain.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.milkservice.domain.model.OtpToken;

import java.util.Optional;

public interface OtpTokenRepository extends MongoRepository<OtpToken, String> {
	Optional<OtpToken> findByEmail(String email);

	void deleteByEmail(String email);
}
