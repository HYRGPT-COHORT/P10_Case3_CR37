package com.deloitte.casestudy.springmvc.exception;

/**
 * Represents the flight id already exists exception class.
 */
public class FlightIdAlreadyExistsException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    /**
     * Creates a new instance.
     */
    public FlightIdAlreadyExistsException() { super(); }
    /**
     * Creates a new instance.
     * @param message the message
     */
    public FlightIdAlreadyExistsException(String message) { super(message); }
    /**
     * Creates a new instance.
     * @param message the message
     * @param cause the cause
     */
    public FlightIdAlreadyExistsException(String message, Throwable cause) { super(message, cause); }
}
