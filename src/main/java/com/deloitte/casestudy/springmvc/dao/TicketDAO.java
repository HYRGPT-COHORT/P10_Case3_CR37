package com.deloitte.casestudy.springmvc.dao;

import org.springframework.stereotype.Repository;

import com.deloitte.casestudy.springmvc.model.Ticket;

import java.util.List;

/**
 * Represents the ticket d a o interface.
 */
@Repository
public interface TicketDAO {

	/**
	 * Executes save operation.
	 * @param ticket the ticket
	 * @return the save result
	 */
	Ticket save(Ticket ticket);

    /**
     * Executes find by id operation.
     * @param ticketId the ticketId
     * @return the find by id result
     */
    Ticket findById(Integer ticketId);

    /**
     * Executes find by booking id operation.
     * @param bookingId the bookingId
     * @return the find by booking id result
     */
    List<Ticket> findByBookingId(Integer bookingId);

    /**
     * Executes update status operation.
     * @param ticketId the ticketId
     * @param status the status
     */
    void updateStatus(Integer ticketId, String status);

    /**
     * Executes delete operation.
     * @param ticketId the ticketId
     */
    void delete(Integer ticketId);

    /**
     * Executes count confirmed tickets by booking id operation.
     * @param bookingId the bookingId
     * @return the count confirmed tickets by booking id result
     */
    int countConfirmedTicketsByBookingId(Integer bookingId);

    /**
     * Executes count confirmed tickets by flight and date operation.
     * @param flightId the flightId
     * @param journeyDate the journeyDate
     * @return the count confirmed tickets by flight and date result
     */
    int countConfirmedTicketsByFlightAndDate(Integer flightId, java.time.LocalDate journeyDate);
}