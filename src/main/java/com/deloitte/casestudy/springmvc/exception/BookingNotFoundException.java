package com.deloitte.casestudy.springmvc.exception;

/**
 * Represents the booking not found exception class.
 */
public class BookingNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    /**
     * Creates a new instance.
     */
    public BookingNotFoundException() { super(); }
    /**
     * Creates a new instance.
     * @param message the message
     */
    public BookingNotFoundException(String message) { super(message); }
    /**
     * Creates a new instance.
     * @param message the message
     * @param cause the cause
     */
    public BookingNotFoundException(String message, Throwable cause) { super(message, cause); }
}
