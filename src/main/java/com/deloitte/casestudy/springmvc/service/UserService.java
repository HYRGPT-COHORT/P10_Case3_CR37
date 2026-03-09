package com.deloitte.casestudy.springmvc.service;

import org.springframework.stereotype.Service;
import com.deloitte.casestudy.springmvc.dto.SignupDTO;
import com.deloitte.casestudy.springmvc.model.User;

/**
 * Represents the user service interface.
 */
@Service
public interface UserService {

	 /**
	  * Executes register operation.
	  * @param signupDTO the signupDTO
	  * @return the register result
	  */
	 User register(SignupDTO signupDTO);

	    /**
	     * Executes login operation.
	     * @param email the email
	     * @param password the password
	     * @return the login result
	     */
	    User login(String email, String password);

	    /**
	     * Executes find by email operation.
	     * @param email the email
	     * @return the find by email result
	     */
	    User findByEmail(String email);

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