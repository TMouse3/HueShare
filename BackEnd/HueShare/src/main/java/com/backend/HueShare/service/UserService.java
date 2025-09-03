package com.backend.HueShare.service;

import com.backend.HueShare.entity.User;
import java.util.List;
import java.util.Optional;

public interface UserService {
    List<User> getAllUsers();
    Optional<User> getUserById(Integer id);
    Optional<User> getUserByEmail(String email);
    User save(User user);
    User saveUser(User user);
    void deleteUser(Integer id);
    boolean existsByEmail(String email);
    User findByEmail(String email);
}
