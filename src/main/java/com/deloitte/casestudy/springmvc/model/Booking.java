package com.deloitte.casestudy.springmvc.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import javax.validation.constraints.Min;

import javax.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * Represents the booking class.
 */
public class Booking {

    private Integer bookingId;

    private Integer userId;

    private Integer flightId;

    @NotNull(message = "Journey date is required")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate journeyDate;

    @NotNull(message = "Number of passengers is required")
    @Min(value = 1, message = "At least 1 passenger is required")
    private Integer numberOfPassengers;

    private BigDecimal totalAmount;
    private String bookingStatus;
    private String bookingDate;

    // Extra fields for UI / joins
    private Flight flight;
    private String userEmail;

    /**
     * Creates a new instance.
     */
    public Booking() {
        this.bookingStatus = "CONFIRMED";
    }

    /**
     * Creates a new instance.
     * @param bookingId the bookingId
     * @param userId the userId
     * @param flightId the flightId
     * @param journeyDate the journeyDate
     * @param numberOfPassengers the numberOfPassengers
     * @param totalAmount the totalAmount
     * @param bookingStatus the bookingStatus
     */
    public Booking(Integer bookingId, Integer userId, Integer flightId, LocalDate journeyDate,
                   Integer numberOfPassengers, BigDecimal totalAmount, String bookingStatus) {

        this.bookingId = bookingId;
        this.userId = userId;
        this.flightId = flightId;
        this.journeyDate = journeyDate;
        this.numberOfPassengers = numberOfPassengers;
        this.totalAmount = totalAmount;
        this.bookingStatus = bookingStatus;
    }

    /**
     * Executes get booking id operation.
     * @return the get booking id result
     */
    public Integer getBookingId() {
        return bookingId;
    }

    /**
     * Executes set booking id operation.
     * @param bookingId the bookingId
     */
    public void setBookingId(Integer bookingId) {
        this.bookingId = bookingId;
    }

    /**
     * Executes get user id operation.
     * @return the get user id result
     */
    public Integer getUserId() {
        return userId;
    }

    /**
     * Executes set user id operation.
     * @param userId the userId
     */
    public void setUserId(Integer userId) {
        this.userId = userId;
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
     * Executes get number of passengers operation.
     * @return the get number of passengers result
     */
    public Integer getNumberOfPassengers() {
        return numberOfPassengers;
    }

    /**
     * Executes set number of passengers operation.
     * @param numberOfPassengers the numberOfPassengers
     */
    public void setNumberOfPassengers(Integer numberOfPassengers) {
        this.numberOfPassengers = numberOfPassengers;
    }

    /**
     * Executes get total amount operation.
     * @return the get total amount result
     */
    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    /**
     * Executes set total amount operation.
     * @param totalAmount the totalAmount
     */
    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    /**
     * Executes get booking status operation.
     * @return the get booking status result
     */
    public String getBookingStatus() {
        return bookingStatus;
    }

    /**
     * Executes set booking status operation.
     * @param bookingStatus the bookingStatus
     */
    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    /**
     * Executes get booking date operation.
     * @return the get booking date result
     */
    public String getBookingDate() {
        return bookingDate;
    }

    /**
     * Executes set booking date operation.
     * @param bookingDate the bookingDate
     */
    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }

    /**
     * Executes get flight operation.
     * @return the get flight result
     */
    public Flight getFlight() {
        return flight;
    }

    /**
     * Executes set flight operation.
     * @param flight the flight
     */
    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    /**
     * Executes get user email operation.
     * @return the get user email result
     */
    public String getUserEmail() {
        return userEmail;
    }

    /**
     * Executes set user email operation.
     * @param userEmail the userEmail
     */
    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    /**
     * Executes to string operation.
     * @return the to string result
     */
    @Override
    public String toString() {
        return "Booking{" +
                "bookingId=" + bookingId +
                ", userId=" + userId +
                ", flightId=" + flightId +
                ", journeyDate=" + journeyDate +
                ", numberOfPassengers=" + numberOfPassengers +
                ", bookingStatus='" + bookingStatus + '\'' +
                '}';
    }
}