package com.alex.project.financialanaliticsauthservice.repository;

import com.alex.project.financialanaliticsauthservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    public Optional<User> findUserByEmail(String username);
    public boolean existsByEmail(String email);
}
