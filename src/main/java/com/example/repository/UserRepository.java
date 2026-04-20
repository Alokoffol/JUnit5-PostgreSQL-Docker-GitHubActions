package com.example.repository;

import com.example.models.User;
import java.util.Optional;

public interface UserRepository {
    User findByEmail(String email);
    void save(User user);
    void update(User user);
    void delete(int id);
    Optional<User> findById(int id);
}