package com.deloitte.casestudy.springmvc.exception;

/**
 * Represents the user already exists exception class.
 */
public class UserAlreadyExistsException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    /**
     * Creates a new instance.
     */
    public UserAlreadyExistsException() { super(); }
    /**
     * Creates a new instance.
     * @param message the message
     */
    public UserAlreadyExistsException(String message) { super(message); }
    /**
     * Creates a new instance.
     * @param message the message
     * @param cause the cause
     */
    public UserAlreadyExistsException(String message, Throwable cause) { super(message, cause); }
}
