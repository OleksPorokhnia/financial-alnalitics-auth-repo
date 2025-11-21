package com.alex.project.financialanaliticsauthservice.service;

import com.alex.project.financialanaliticsauthservice.dto.RegistrationDto;
import com.alex.project.financialanaliticsauthservice.entity.Role;
import com.alex.project.financialanaliticsauthservice.entity.User;
import com.alex.project.financialanaliticsauthservice.exception.RoleNotFoundException;
import com.alex.project.financialanaliticsauthservice.exception.UserAlreadyExistException;
import com.alex.project.financialanaliticsauthservice.exception.UserException;
import com.alex.project.financialanaliticsauthservice.repository.RoleRepository;
import com.alex.project.financialanaliticsauthservice.repository.UserRepository;
import com.alex.project.financialanaliticsauthservice.utils.JwtService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;
    private final JwtService jwtService;

    @Autowired
    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       RoleRepository roleRepository, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.roleRepository = roleRepository;
        this.jwtService = jwtService;
    }

    @Transactional
    public User regisration(RegistrationDto registrationDto) throws UserException {
        if(userRepository.existsByEmail(registrationDto.getEmail())) {
            throw new UserAlreadyExistException("User with this email already exists");
        }

        Role userRole = roleRepository.findByRole("ROLE_USER")
                .orElseThrow(() -> new RoleNotFoundException("ROLE_USER not found"));

        User user = new User();
        user.setEmail(registrationDto.getEmail());
        user.setPassword(passwordEncoder.encode(registrationDto.getPassword()));
        user.setFirstname(registrationDto.getFirstName());
        user.setFamily(registrationDto.getLastName());

        user.getRoles().add(userRole);

        return userRepository.save(user);
    }
}
