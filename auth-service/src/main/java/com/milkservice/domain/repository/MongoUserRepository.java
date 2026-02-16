package com.milkservice.domain.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.milkservice.domain.model.User;

@Repository
public interface MongoUserRepository
        extends MongoRepository<User, String>,
                UserRepository {
}
