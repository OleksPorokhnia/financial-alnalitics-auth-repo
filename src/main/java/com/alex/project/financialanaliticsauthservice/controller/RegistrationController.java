package com.alex.project.financialanaliticsauthservice.controller;

import com.alex.project.financialanaliticsauthservice.dto.RegistrationDto;
import com.alex.project.financialanaliticsauthservice.entity.User;
import com.alex.project.financialanaliticsauthservice.service.UserService;
import com.alex.project.financialanaliticsauthservice.utils.CustomUserDetails;
import com.alex.project.financialanaliticsauthservice.utils.CustomUserDetailsService;
import com.alex.project.financialanaliticsauthservice.utils.JwtService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class RegistrationController {

    private final UserService userService;
    private final JwtService jwtService;
    @Autowired
    public RegistrationController(UserService userService,
                                  JwtService jwtService) {
        this.userService = userService;
        this.jwtService = jwtService;
    }

    @PostMapping("/registration")
    public ResponseEntity<?> registration(@Valid @RequestBody RegistrationDto registrationDto) {
        User user = userService.regisration(registrationDto);

        CustomUserDetails userDetails = new CustomUserDetails(user);

        String jwt = jwtService.generateToken(userDetails);

        return ResponseEntity.ok(jwt);
    }
}
