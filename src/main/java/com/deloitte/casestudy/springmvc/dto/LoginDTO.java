package com.deloitte.casestudy.springmvc.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;

/**
 * Represents the login d t o class.
 */
public class LoginDTO {

    @Email(message = "Invalid email format")
    @NotEmpty(message = "Email is required")
    private String email;

    @NotEmpty(message = "Password is required")
    private String password;

    /**
     * Creates a new instance.
     */
    public LoginDTO() {
    }

    // GETTERS

    /**
     * Executes get email operation.
     * @return the get email result
     */
    public String getEmail() {
        return email;
    }

    /**
     * Executes get password operation.
     * @return the get password result
     */
    public String getPassword() {
        return password;
    }

    // SETTERS

    /**
     * Executes set email operation.
     * @param email the email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Executes set password operation.
     * @param password the password
     */
    public void setPassword(String password) {
        this.password = password;
    }
}