package com.deloitte.casestudy.springmvc.dto;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalTime;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * Represents the add flight d t o class.
 */
public class AddFlightDTO {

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
    @Min(value = 20, message = "Seats must be at least 20")
	private Integer totalSeats;

	/**
	 * Default constructor sets sensible defaults for a new flight.
	 */
	public AddFlightDTO() {
		this.totalSeats = 20;
	}

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be positive")
    private BigDecimal price;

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

    

}