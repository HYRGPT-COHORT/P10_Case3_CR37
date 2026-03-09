package com.deloitte.casestudy.springmvc.exception;

/**
 * Represents the ticket not found exception class.
 */
public class TicketNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    /**
     * Creates a new instance.
     */
    public TicketNotFoundException() { super(); }
    /**
     * Creates a new instance.
     * @param message the message
     */
    public TicketNotFoundException(String message) { super(message); }
    /**
     * Creates a new instance.
     * @param message the message
     * @param cause the cause
     */
    public TicketNotFoundException(String message, Throwable cause) { super(message, cause); }
}
