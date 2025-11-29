package com.nextmatch.backend.repository;

import com.nextmatch.backend.model.Team;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TeamRepository extends MongoRepository<Team, String> {
    List<Team> findByUserId(String userId);
    boolean existsByNombre(String nombre);
}
