package com.deloitte.casestudy.springmvc.dto;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;

import java.time.LocalDate;
import java.util.List;

/**
 * Represents the booking request d t o class.
 */
public class BookingRequestDTO {

    @NotNull
    private Integer flightId;

    @NotNull
    private Integer userId;

	@NotNull
    private LocalDate journeyDate;

    @Positive
    private Integer numberOfPassengers;

    private List<PassengerDTO> passengers;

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
	 * Executes get passengers operation.
	 * @return the get passengers result
	 */
	public List<PassengerDTO> getPassengers() {
		return passengers;
	}

	/**
	 * Executes set passengers operation.
	 * @param passengers the passengers
	 */
	public void setPassengers(List<PassengerDTO> passengers) {
		this.passengers = passengers;
	}

    
}