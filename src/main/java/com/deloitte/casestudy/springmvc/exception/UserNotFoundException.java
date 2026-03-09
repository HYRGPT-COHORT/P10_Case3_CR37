package com.deloitte.casestudy.springmvc.exception;

/**
 * Represents the user not found exception class.
 */
public class UserNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    /**
     * Creates a new instance.
     */
    public UserNotFoundException() { super(); }
    /**
     * Creates a new instance.
     * @param message the message
     */
    public UserNotFoundException(String message) { super(message); }
    /**
     * Creates a new instance.
     * @param message the message
     * @param cause the cause
     */
    public UserNotFoundException(String message, Throwable cause) { super(message, cause); }
}
