package com.deloitte.casestudy.springmvc.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import com.deloitte.casestudy.springmvc.dao.UserDAO;
import com.deloitte.casestudy.springmvc.dto.SignupDTO;
import com.deloitte.casestudy.springmvc.model.User;
import com.deloitte.casestudy.springmvc.service.UserService;
import com.deloitte.casestudy.springmvc.exception.UserAlreadyExistsException;
import com.deloitte.casestudy.springmvc.exception.UserNotFoundException;

/**
 * Represents the user service impl class.
 */
@Service
public class UserServiceImpl implements UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    @Autowired
    private UserDAO userDAO;

    // ================= REGISTER =================

    /**
     * Executes register operation.
     * @param signupDTO the signupDTO
     * @return the register result
     */
    public User register(SignupDTO signupDTO) {

        logger.info("Registering new user with email: {}", signupDTO.getEmail());

        if (userDAO.existsByEmail(signupDTO.getEmail())) {
            logger.warn("User with email {} already exists", signupDTO.getEmail());
            throw new UserAlreadyExistsException("Email already registered");
        }

        // Convert DTO → Entity
        User user = new User();
        user.setEmail(signupDTO.getEmail());
        user.setPassword(signupDTO.getPassword());
        user.setRole(signupDTO.getRole());

        User savedUser = userDAO.save(user);

        logger.info("User registered successfully with ID: {}", savedUser.getUserId());

        return savedUser;
    }

    // ================= LOGIN =================

    /**
     * Executes login operation.
     * @param email the email
     * @param password the password
     * @return the login result
     */
    public User login(String email, String password) {

        logger.info("Login attempt for email: {}", email);

        User user;
        try {
            user = userDAO.findByEmailAndPassword(email, password);
        } catch (EmptyResultDataAccessException ex) {
            logger.warn("Login failed for email: {}", email);
            throw new UserNotFoundException("Incorrect email or password");
        }

        if (user == null) {
            logger.warn("Login failed for email: {}", email);
            throw new UserNotFoundException("Incorrect email or password");
        }

        logger.info("Login successful for user: {}", email);

        return user;
    }

    // ================= FIND METHODS =================

    /**
     * Executes find by email operation.
     * @param email the email
     * @return the find by email result
     */
    public User findByEmail(String email) {
        return userDAO.findByEmail(email);
    }

    /**
     * Executes find by id operation.
     * @param userId the userId
     * @return the find by id result
     */
    public User findById(Integer userId) {
        return userDAO.findById(userId);
    }

    /**
     * Executes exists by email operation.
     * @param email the email
     * @return the exists by email result
     */
    public boolean existsByEmail(String email) {
        return userDAO.existsByEmail(email);
    }
}