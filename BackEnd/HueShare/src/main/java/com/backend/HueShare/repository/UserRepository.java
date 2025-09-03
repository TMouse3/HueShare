package com.backend.HueShare.repository;

import com.backend.HueShare.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByEmail(String email);
    Optional<User> findByUserFullName(String userFullName);
    boolean existsByEmail(String email);
}
