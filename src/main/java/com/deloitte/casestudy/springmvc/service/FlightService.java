package com.deloitte.casestudy.springmvc.service;


import com.deloitte.casestudy.springmvc.dto.AddFlightDTO;
import com.deloitte.casestudy.springmvc.model.Flight;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Represents the flight service interface.
 */
@Service
/**
 * Executes add flight operation.
 * @param dto the dto
 * @return the add flight result
 */
public interface FlightService {Flight addFlight(AddFlightDTO dto);

/**
 * Executes find by id operation.
 * @param flightId the flightId
 * @return the find by id result
 */
Flight findById(Integer flightId);

/**
 * Executes search flights operation.
 * @param source the source
 * @param destination the destination
 * @return the search flights result
 */
List<Flight> searchFlights(String source, String destination);

/**
 * Executes check seat availability operation.
 * @param flightId the flightId
 * @param requiredSeats the requiredSeats
 * @return the check seat availability result
 */
/**
 * Executes check seat availability operation.
 * @param flightId the flightId
 * @param requiredSeats the requiredSeats
 * @param journeyDate the journeyDate
 * @return the check seat availability result
 */
boolean checkSeatAvailability(Integer flightId, Integer requiredSeats, java.time.LocalDate journeyDate);
}