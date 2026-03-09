package com.deloitte.casestudy.springmvc.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.casestudy.springmvc.dao.BookingDAO;
import com.deloitte.casestudy.springmvc.dao.TicketDAO;
import com.deloitte.casestudy.springmvc.model.Booking;
import com.deloitte.casestudy.springmvc.model.Ticket;
import com.deloitte.casestudy.springmvc.service.TicketService;

import java.util.List;

/**
 * Represents the ticket service impl class.
 */
@Service
public class TicketServiceImpl implements TicketService {

    private static final Logger logger =
            LoggerFactory.getLogger(TicketService.class);

    @Autowired
    private TicketDAO ticketDAO;

    @Autowired
    private BookingDAO bookingDAO;

    /**
     * Executes get tickets by booking id operation.
     * @param bookingId the bookingId
     * @return the get tickets by booking id result
     */
    public List<Ticket> getTicketsByBookingId(Integer bookingId) {

        logger.info("Fetching tickets for booking ID {}", bookingId);

        List<Ticket> tickets = ticketDAO.findByBookingId(bookingId);

        if (tickets == null || tickets.isEmpty()) {
            return tickets;
        }

        Booking booking = bookingDAO.findById(bookingId);

        for (Ticket ticket : tickets) {
            ticket.setBooking(booking);
        }

        return tickets;
    }

    /**
     * Executes find by id operation.
     * @param ticketId the ticketId
     * @return the find by id result
     */
    public Ticket findById(Integer ticketId) {

        logger.info("Fetching ticket ID {}", ticketId);

        return ticketDAO.findById(ticketId);
    }
}