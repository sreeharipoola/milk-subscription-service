package com.milkservice.domain.repository;


import org.springframework.data.mongodb.repository.MongoRepository;

import com.milkservice.domain.model.User;

import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {

    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
