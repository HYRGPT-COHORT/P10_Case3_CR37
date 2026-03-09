package com.deloitte.casestudy.springmvc.model;

/**
 * Represents the user class.
 */
public class User {

    private Integer userId;
    private String email;
    private String password;
    private String role;
    private String createdAt;

    /**
     * Creates a new instance.
     */
    public User() {
    }

    /**
     * Creates a new instance.
     * @param userId the userId
     * @param email the email
     * @param password the password
     * @param role the role
     * @param createdAt the createdAt
     */
    public User(Integer userId, String email, String password, String role, String createdAt) {
        this.userId = userId;
        this.email = email;
        this.password = password;
        this.role = role;
        this.createdAt = createdAt;
    }

    // ================= GETTERS & SETTERS =================

    /**
     * Executes get user id operation.
     * @return the get user id result
     */
    public Integer getUserId() {
        return userId;
    }

    /**
     * Executes set user id operation.
     * @param userId the userId
     */
    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    /**
     * Executes get email operation.
     * @return the get email result
     */
    public String getEmail() {
        return email;
    }

    /**
     * Executes set email operation.
     * @param email the email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Executes get password operation.
     * @return the get password result
     */
    public String getPassword() {
        return password;
    }

    /**
     * Executes set password operation.
     * @param password the password
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Executes get role operation.
     * @return the get role result
     */
    public String getRole() {
        return role;
    }

    /**
     * Executes set role operation.
     * @param role the role
     */
    public void setRole(String role) {
        this.role = role;
    }

    /**
     * Executes get created at operation.
     * @return the get created at result
     */
    public String getCreatedAt() {
        return createdAt;
    }

    /**
     * Executes set created at operation.
     * @param createdAt the createdAt
     */
    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    // ================= TO STRING =================

    /**
     * Executes to string operation.
     * @return the to string result
     */
    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                ", createdAt='" + createdAt + '\'' +
                '}';
    }
}
