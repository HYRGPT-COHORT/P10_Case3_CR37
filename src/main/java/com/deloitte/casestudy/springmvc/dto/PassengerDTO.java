package com.deloitte.casestudy.springmvc.dto;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

/**
 * Represents the passenger d t o class.
 */
public class PassengerDTO {

    @NotBlank(message = "Passenger name is required")
    @Pattern(regexp = "^[A-Za-z ]+$", message = "Name must contain only letters")
    private String passengerName;

    @NotNull(message = "Passenger age is required")
    @Min(value = 1, message = "Age must be at least 1")
    @Max(value = 120, message = "Age must be less than or equal to 120")
    private Integer passengerAge;

    @NotBlank(message = "Gender is required")
    private String passengerGender;

    /**
     * Executes get passenger name operation.
     * @return the get passenger name result
     */
    public String getPassengerName() {
        return passengerName;
    }

    /**
     * Executes set passenger name operation.
     * @param passengerName the passengerName
     */
    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    /**
     * Executes get passenger age operation.
     * @return the get passenger age result
     */
    public Integer getPassengerAge() {
        return passengerAge;
    }

    /**
     * Executes set passenger age operation.
     * @param passengerAge the passengerAge
     */
    public void setPassengerAge(Integer passengerAge) {
        this.passengerAge = passengerAge;
    }

    /**
     * Executes get passenger gender operation.
     * @return the get passenger gender result
     */
    public String getPassengerGender() {
        return passengerGender;
    }

    /**
     * Executes set passenger gender operation.
     * @param passengerGender the passengerGender
     */
    public void setPassengerGender(String passengerGender) {
        this.passengerGender = passengerGender;
    }
}