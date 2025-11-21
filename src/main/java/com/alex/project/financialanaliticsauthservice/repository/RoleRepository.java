package com.alex.project.financialanaliticsauthservice.repository;

import com.alex.project.financialanaliticsauthservice.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Integer> {
    Optional<Role> findByRole(String name);
}
