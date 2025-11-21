package com.alex.project.financialanaliticsauthservice.dto;

import com.alex.project.financialanaliticsauthservice.custom_annotation.ValidPassword;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class RegistrationDto {

    @NotNull
    @NotBlank
    @Size(min = 2)
    private String firstName;

    @NotNull
    @NotBlank
    @Size(min = 5)
    private String lastName;

    @NotNull
    @NotBlank
    @Email
    private String email;

    @NotNull
    @NotBlank
//    @ValidPassword
    private String password;

    public RegistrationDto(String firstName, String lastName, String email, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
    }

    public @NotNull @NotBlank @Size(min = 2) String getFirstName() {
        return firstName;
    }

    public void setFirstName(@NotNull @NotBlank @Size(min = 2) String firstName) {
        this.firstName = firstName;
    }

    public @NotNull @NotBlank @Size(min = 5) String getLastName() {
        return lastName;
    }

    public void setLastName(@NotNull @NotBlank @Size(min = 5) String lastName) {
        this.lastName = lastName;
    }

    public @NotNull @NotBlank @Email String getEmail() {
        return email;
    }

    public void setEmail(@NotNull @NotBlank @Email String email) {
        this.email = email;
    }

    public @NotNull @NotBlank String getPassword() {
        return password;
    }

    public void setPassword(@NotNull @NotBlank String password) {
        this.password = password;
    }
}
