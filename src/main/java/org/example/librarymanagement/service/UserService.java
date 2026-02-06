package org.example.librarymanagement.service;

import org.example.librarymanagement.model.User;

import java.util.Optional;

public interface UserService {
    void save(User user);

    Optional<User> findByUsername(String username);
}
