package com.example.platform.identity.domain;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository {
    User save(User user);
    
    Optional<User> findById(UUID id);
    
    Optional<User> findByEmail(String email);
    
    boolean existsByEmail(String email);
    
    void delete(User user);
}

