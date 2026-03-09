package com.deloitte.casestudy.springmvc.exception;

/**
 * Represents the flight not found exception class.
 */
public class FlightNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    /**
     * Creates a new instance.
     */
    public FlightNotFoundException() { super(); }
    /**
     * Creates a new instance.
     * @param message the message
     */
    public FlightNotFoundException(String message) { super(message); }
    /**
     * Creates a new instance.
     * @param message the message
     * @param cause the cause
     */
    public FlightNotFoundException(String message, Throwable cause) { super(message, cause); }
}
