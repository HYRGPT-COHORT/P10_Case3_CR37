package com.deloitte.casestudy.springmvc.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;

/**
 * Represents the signup d t o class.
 */
public class SignupDTO {

  

    @Email(message = "Invalid email format")
    @NotEmpty(message = "Email is required")
    private String email;

    @NotEmpty(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    @NotEmpty(message = "Role is required")
    private String role;

    /**
     * Creates a new instance.
     */
    public SignupDTO() {
    }

    // ================= GETTERS =================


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

    /**
     * Executes get role operation.
     * @return the get role result
     */
    public String getRole() {
        return role;
    }

    // ================= SETTERS =================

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

    /**
     * Executes set role operation.
     * @param role the role
     */
    public void setRole(String role) {
        this.role = role;
    }
}