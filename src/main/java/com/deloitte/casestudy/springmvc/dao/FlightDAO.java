package com.deloitte.casestudy.springmvc.dao;

import com.deloitte.casestudy.springmvc.model.Flight;

import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Represents the flight d a o interface.
 */
@Repository
public interface FlightDAO {

	/**
	 * Executes save operation.
	 * @param flight the flight
	 * @return the save result
	 */
	Flight save(Flight flight);

    /**
     * Executes find by id operation.
     * @param flightId the flightId
     * @return the find by id result
     */
    Flight findById(Integer flightId);

    /**
     * Executes find by flight number operation.
     * @param flightNumber the flightNumber
     * @return the find by flight number result
     */
    Flight findByFlightNumber(String flightNumber);

    /**
     * Executes find by source and destination operation.
     * @param source the source
     * @param destination the destination
     * @return the find by source and destination result
     */
    List<Flight> findBySourceAndDestination(String source, String destination);


    /**
     * Executes exists by flight number operation.
     * @param flightNumber the flightNumber
     * @return the exists by flight number result
     */
    boolean existsByFlightNumber(String flightNumber);
}