package com.deloitte.casestudy.springmvc.dao;

import org.springframework.stereotype.Repository;

import com.deloitte.casestudy.springmvc.model.User;

/**
 * Represents the user d a o interface.
 */
@Repository
public interface UserDAO {

	/**
	 * Executes save operation.
	 * @param user the user
	 * @return the save result
	 */
	User save(User user);

    /**
     * Executes find by email operation.
     * @param email the email
     * @return the find by email result
     */
    User findByEmail(String email);

    /**
     * Executes find by email and password operation.
     * @param email the email
     * @param password the password
     * @return the find by email and password result
     */
    User findByEmailAndPassword(String email, String password);

    /**
     * Executes find by id operation.
     * @param userId the userId
     * @return the find by id result
     */
    User findById(Integer userId);

    /**
     * Executes exists by email operation.
     * @param email the email
     * @return the exists by email result
     */
    boolean existsByEmail(String email);
}