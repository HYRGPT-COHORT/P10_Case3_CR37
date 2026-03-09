package com.deloitte.casestudy.springmvc.service;

import org.springframework.stereotype.Service;
import com.deloitte.casestudy.springmvc.model.Ticket;

import java.util.List;

/**
 * Represents the ticket service interface.
 */
@Service
public interface TicketService {
	 /**
	  * Executes get tickets by booking id operation.
	  * @param bookingId the bookingId
	  * @return the get tickets by booking id result
	  */
	 List<Ticket> getTicketsByBookingId(Integer bookingId);

	    /**
	     * Executes find by id operation.
	     * @param ticketId the ticketId
	     * @return the find by id result
	     */
	    Ticket findById(Integer ticketId);
}