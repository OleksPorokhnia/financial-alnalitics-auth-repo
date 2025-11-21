package com.alex.project.financialanaliticsauthservice.service;

import com.alex.project.financialanaliticsauthservice.dto.RegistrationDto;
import com.alex.project.financialanaliticsauthservice.entity.Role;
import com.alex.project.financialanaliticsauthservice.entity.User;
import com.alex.project.financialanaliticsauthservice.exception.UserAlreadyExistException;
import com.alex.project.financialanaliticsauthservice.repository.RoleRepository;
import com.alex.project.financialanaliticsauthservice.repository.UserRepository;
import com.alex.project.financialanaliticsauthservice.utils.JwtService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @Mock
    private RoleRepository roleRepository;

    @InjectMocks
    private UserService userService;

    @Captor
    private ArgumentCaptor<User> userCaptor;

    @Test
    public void registerUserWithValidData(){
        RegistrationDto registrationDto = new RegistrationDto("Aleksandr", "Porokhnia", "a@gmail.com", "12345");

        when(userRepository.existsByEmail("a@gmail.com")).thenReturn(false);
        when(roleRepository.findByRole("ROLE_USER")).thenReturn(Optional.of(new Role(1, "ROLE_USER")));

        userService.regisration(registrationDto);

        verify(userRepository).save(userCaptor.capture());

        User user = userCaptor.getValue();
        assertEquals("a@gmail.com", user.getEmail());
        assertEquals("Aleksandr", user.getFirstname());
        assertEquals("Porokhnia", user.getFamily());
    }

    @Test
    public void registerUserAlreadyExist(){
        RegistrationDto registrationDto = new RegistrationDto("Aleksandr", "Porokhnia", "a@gmail.com", "12345");

        when(userRepository.existsByEmail("a@gmail.com")).thenReturn(true);

        assertThrows(UserAlreadyExistException.class, () -> userService.regisration(registrationDto));

        verify(userRepository, never()).save(any());
    }
}
