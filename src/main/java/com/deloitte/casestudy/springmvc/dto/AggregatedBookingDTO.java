package com.deloitte.casestudy.springmvc.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Represents the aggregated booking d t o class.
 */
public class AggregatedBookingDTO {

    private Integer flightId;
    private String flightNumber;
    private String source;
    private String destination;
    private LocalDate journeyDate;
    private int totalPassengers;
    private int totalBookings;
    private BigDecimal totalRevenue;
    private int daysUntilJourney;

    /**
     * Creates a new instance.
     */
    public AggregatedBookingDTO() {}

    /**
     * Executes get flight id operation.
     * @return the get flight id result
     */
    public Integer getFlightId() {
        return flightId;
    }

    /**
     * Executes set flight id operation.
     * @param flightId the flightId
     */
    public void setFlightId(Integer flightId) {
        this.flightId = flightId;
    }

    /**
     * Executes get flight number operation.
     * @return the get flight number result
     */
    public String getFlightNumber() {
        return flightNumber;
    }

    /**
     * Executes set flight number operation.
     * @param flightNumber the flightNumber
     */
    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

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

    /**
     * Executes get journey date operation.
     * @return the get journey date result
     */
    public LocalDate getJourneyDate() {
        return journeyDate;
    }

    /**
     * Executes set journey date operation.
     * @param journeyDate the journeyDate
     */
    public void setJourneyDate(LocalDate journeyDate) {
        this.journeyDate = journeyDate;
    }

    /**
     * Executes get total passengers operation.
     * @return the get total passengers result
     */
    public int getTotalPassengers() {
        return totalPassengers;
    }

    /**
     * Executes set total passengers operation.
     * @param totalPassengers the totalPassengers
     */
    public void setTotalPassengers(int totalPassengers) {
        this.totalPassengers = totalPassengers;
    }

    /**
     * Executes get total bookings operation.
     * @return the get total bookings result
     */
    public int getTotalBookings() {
        return totalBookings;
    }

    /**
     * Executes set total bookings operation.
     * @param totalBookings the totalBookings
     */
    public void setTotalBookings(int totalBookings) {
        this.totalBookings = totalBookings;
    }

    /**
     * Executes get total revenue operation.
     * @return the get total revenue result
     */
    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }

    /**
     * Executes set total revenue operation.
     * @param totalRevenue the totalRevenue
     */
    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    /**
     * Executes get days until journey operation.
     * @return the get days until journey result
     */
    public int getDaysUntilJourney() {
        return daysUntilJourney;
    }

    /**
     * Executes set days until journey operation.
     * @param daysUntilJourney the daysUntilJourney
     */
    public void setDaysUntilJourney(int daysUntilJourney) {
        this.daysUntilJourney = daysUntilJourney;
    }
}
