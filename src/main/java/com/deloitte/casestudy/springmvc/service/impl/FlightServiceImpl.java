package com.deloitte.casestudy.springmvc.service.impl;

import com.deloitte.casestudy.springmvc.dao.FlightDAO;
import com.deloitte.casestudy.springmvc.dto.AddFlightDTO;
import com.deloitte.casestudy.springmvc.model.Flight;
import com.deloitte.casestudy.springmvc.service.FlightService;
import com.deloitte.casestudy.springmvc.exception.FlightIdAlreadyExistsException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Represents the flight service impl class.
 */
@Service
public class FlightServiceImpl implements FlightService {

    private static final Logger logger = LoggerFactory.getLogger(FlightService.class);

    @Autowired
    private FlightDAO flightDAO;

    @Autowired
    private com.deloitte.casestudy.springmvc.dao.TicketDAO ticketDAO;

    // ================= ADD FLIGHT =================

    /**
     * Executes add flight operation.
     * @param dto the dto
     * @return the add flight result
     */
    public Flight addFlight(AddFlightDTO dto) {

        logger.info("Adding new flight with number: {}", dto.getFlightNumber());

        if (flightDAO.existsByFlightNumber(dto.getFlightNumber())) {

            logger.warn("Flight with number {} already exists", dto.getFlightNumber());

            throw new FlightIdAlreadyExistsException("Flight number already exists");
        }

        Flight flight = new Flight();

        flight.setFlightNumber(dto.getFlightNumber());
        flight.setSource(dto.getSource());
        flight.setDestination(dto.getDestination());
        flight.setDepartureTime(dto.getDepartureTime());
        flight.setArrivalTime(dto.getArrivalTime());
        flight.setTotalSeats(dto.getTotalSeats());
        flight.setAvailableSeats(dto.getTotalSeats());
        flight.setPrice(dto.getPrice());

        Flight savedFlight = flightDAO.save(flight);

        logger.info("Flight added successfully with ID {}", savedFlight.getFlightId());

        return savedFlight;
    }

    // ================= FIND FLIGHT =================

    /**
     * Executes find by id operation.
     * @param flightId the flightId
     * @return the find by id result
     */
    public Flight findById(Integer flightId) {

        logger.info("Fetching flight with ID {}", flightId);

        Flight flight = flightDAO.findById(flightId);

        if (flight == null) {
            logger.warn("Flight not found for ID {}", flightId);
            throw new com.deloitte.casestudy.springmvc.exception.FlightNotFoundException("Flight not found");
        }

        return flight;
    }

    // ================= SEARCH FLIGHTS =================

    /**
     * Executes search flights operation.
     * @param source the source
     * @param destination the destination
     * @return the search flights result
     */
    public List<Flight> searchFlights(String source, String destination) {

        logger.info("Searching flights from {} to {}", source, destination);

        return flightDAO.findBySourceAndDestination(source, destination);
    }

    /**
     * Executes check seat availability operation.
     * @param flightId the flightId
     * @param requiredSeats the requiredSeats
     * @param journeyDate the journeyDate
     * @return the check seat availability result
     */
    @Override
    public boolean checkSeatAvailability(Integer flightId, Integer requiredSeats, java.time.LocalDate journeyDate) {

        Flight flight = flightDAO.findById(flightId);

        if (flight == null) {

            logger.warn("Flight not found for ID {}", flightId);

            return false;
        }

        int confirmed = ticketDAO.countConfirmedTicketsByFlightAndDate(flightId, journeyDate);

        int availableOnDate = flight.getTotalSeats() - confirmed;

        return availableOnDate >= requiredSeats;
    }
}