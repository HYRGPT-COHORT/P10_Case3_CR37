package com.deloitte.casestudy.springmvc.model;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalTime;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * Represents the flight class.
 */
public class Flight {
    private Integer flightId;

    @NotEmpty(message = "Flight number is required")
    private String flightNumber;

    @NotEmpty(message = "Source is required")
    private String source;

    @NotEmpty(message = "Destination is required")
    private String destination;

    @NotNull(message = "Departure time is required")
    @DateTimeFormat(pattern = "HH:mm")
    private LocalTime departureTime;

    @NotNull(message = "Arrival time is required")
    @DateTimeFormat(pattern = "HH:mm")
    private LocalTime arrivalTime;

    @NotNull(message = "Total seats is required")
    @Positive(message = "Total seats must be positive")
    private Integer totalSeats;

    private Integer availableSeats;

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be positive")
    private BigDecimal price;

    private String createdAt;

    /**
     * Creates a new instance.
     */
    public Flight() {
        this.totalSeats = 20;
        this.availableSeats = 20;
    }

    /**
     * Creates a new instance.
     * @param flightId the flightId
     * @param flightNumber the flightNumber
     * @param source the source
     * @param destination the destination
     * @param departureTime the departureTime
     * @param arrivalTime the arrivalTime
     * @param totalSeats the totalSeats
     * @param availableSeats the availableSeats
     * @param price the price
     */
    public Flight(Integer flightId, String flightNumber, String source, String destination,
                  LocalTime departureTime, LocalTime arrivalTime, Integer totalSeats,
                  Integer availableSeats, BigDecimal price) {
        this.flightId = flightId;
        this.flightNumber = flightNumber;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
        this.price = price;
    }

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
     * Executes get departure time operation.
     * @return the get departure time result
     */
    public LocalTime getDepartureTime() {
        return departureTime;
    }

    /**
     * Executes set departure time operation.
     * @param departureTime the departureTime
     */
    public void setDepartureTime(LocalTime departureTime) {
        this.departureTime = departureTime;
    }

    /**
     * Executes get arrival time operation.
     * @return the get arrival time result
     */
    public LocalTime getArrivalTime() {
        return arrivalTime;
    }

    /**
     * Executes set arrival time operation.
     * @param arrivalTime the arrivalTime
     */
    public void setArrivalTime(LocalTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    /**
     * Executes get total seats operation.
     * @return the get total seats result
     */
    public Integer getTotalSeats() {
        return totalSeats;
    }

    /**
     * Executes set total seats operation.
     * @param totalSeats the totalSeats
     */
    public void setTotalSeats(Integer totalSeats) {
        this.totalSeats = totalSeats;
    }

    /**
     * Executes get available seats operation.
     * @return the get available seats result
     */
    public Integer getAvailableSeats() {
        return availableSeats;
    }

    /**
     * Executes set available seats operation.
     * @param availableSeats the availableSeats
     */
    public void setAvailableSeats(Integer availableSeats) {
        this.availableSeats = availableSeats;
    }

    /**
     * Executes get price operation.
     * @return the get price result
     */
    public BigDecimal getPrice() {
        return price;
    }

    /**
     * Executes set price operation.
     * @param price the price
     */
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    /**
     * Executes get created at operation.
     * @return the get created at result
     */
    public String getCreatedAt() {
        return createdAt;
    }

    /**
     * Executes set created at operation.
     * @param createdAt the createdAt
     */
    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    /**
     * Executes to string operation.
     * @return the to string result
     */
    @Override
    public String toString() {
        return "Flight{" +
                "flightId=" + flightId +
                ", flightNumber='" + flightNumber + '\'' +
                ", source='" + source + '\'' +
                ", destination='" + destination + '\'' +
                ", availableSeats=" + availableSeats +
                '}';
    }
}
