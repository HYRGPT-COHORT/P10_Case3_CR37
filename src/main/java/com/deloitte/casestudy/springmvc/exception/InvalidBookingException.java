package com.deloitte.casestudy.springmvc.exception;

/**
 * Represents the invalid booking exception class.
 */
public class InvalidBookingException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    /**
     * Creates a new instance.
     */
    public InvalidBookingException() { super(); }
    /**
     * Creates a new instance.
     * @param message the message
     */
    public InvalidBookingException(String message) { super(message); }
    /**
     * Creates a new instance.
     * @param message the message
     * @param cause the cause
     */
    public InvalidBookingException(String message, Throwable cause) { super(message, cause); }
}
