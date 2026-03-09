package com.deloitte.casestudy.springmvc.dto;

import javax.validation.constraints.NotEmpty;

/**
 * Represents the flight search d t o class.
 */
public class FlightSearchDTO {

    @NotEmpty(message = "Source is required")
    private String source;

    @NotEmpty(message = "Destination is required")
    private String destination;

    /**
     * Executes get source operation.
     * @return the get source result
     */
    public String getSource() {
        return source;
    }

    /**
     * Executes set source operation.
     * @param source the source
     */
    public void setSource(String source) {
        this.source = source;
    }

    /**
     * Executes get destination operation.
     * @return the get destination result
     */
    public String getDestination() {
        return destination;
    }

    /**
     * Executes set destination operation.
     * @param destination the destination
     */
    public void setDestination(String destination) {
        this.destination = destination;
    }
}