package com.saicharan.ai_recruitment_platform.repository;

import com.saicharan.ai_recruitment_platform.entity.Role;
import com.saicharan.ai_recruitment_platform.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByRole(Role role);

}