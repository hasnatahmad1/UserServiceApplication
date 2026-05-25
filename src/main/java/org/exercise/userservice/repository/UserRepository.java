package org.exercise.userservice.repository;

import org.exercise.userservice.dto.User;

public interface UserRepository {
    void save(User user);
    User findByEmail(String email);
}