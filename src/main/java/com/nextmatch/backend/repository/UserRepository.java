package com.nextmatch.backend.repository;

import com.nextmatch.backend.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByCorreo(String correo);
    boolean existsByCorreo(String correo);
}
