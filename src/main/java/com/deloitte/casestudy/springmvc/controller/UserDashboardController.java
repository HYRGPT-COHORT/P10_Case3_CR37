package com.deloitte.casestudy.springmvc.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.deloitte.casestudy.springmvc.model.Booking;
import com.deloitte.casestudy.springmvc.model.Flight;
import com.deloitte.casestudy.springmvc.model.Ticket;
import com.deloitte.casestudy.springmvc.exception.BookingNotFoundException;

import com.deloitte.casestudy.springmvc.service.BookingService;
import com.deloitte.casestudy.springmvc.service.TicketService;
import com.deloitte.casestudy.springmvc.service.FlightService;

import javax.servlet.http.HttpSession;

import java.util.List;

/**
 * Represents the user dashboard controller class.
 */
@Controller
@RequestMapping("/user")
public class UserDashboardController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private TicketService ticketService;

    @Autowired
    private FlightService flightService;


    // ================= USER DASHBOARD =================

    /**
     * Executes show dashboard operation.
     * @param session the session
     * @param model the model
     * @return the show dashboard result
     */
    @GetMapping("/dashboard")
    public String showDashboard(HttpSession session, Model model) {

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/login";
        }

        String userRole = (String) session.getAttribute("userRole");

        if (!"USER".equalsIgnoreCase(userRole)) {
            return "redirect:/admin/dashboard";
        }

        model.addAttribute("userEmail", session.getAttribute("userEmail"));

        return "user-dashboard";
    }


    // ================= MY BOOKINGS =================

    /**
     * Executes show my bookings operation.
     * @param session the session
     * @param model the model
     * @return the show my bookings result
     */
    @GetMapping("/myBookings")
    public String showMyBookings(HttpSession session, Model model) {

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/login";
        }

        List<Booking> bookings =
                bookingService.getBookingsByUserId(userId);

        model.addAttribute("bookings", bookings);
        model.addAttribute("userEmail", session.getAttribute("userEmail"));

        return "my-bookings";
    }


    // ================= VIEW TICKETS =================

    /**
     * Executes view tickets operation.
     * @param bookingId the bookingId
     * @param session the session
     * @param model the model
     * @return the view tickets result
     */
    @GetMapping("/viewTickets")
    public String viewTickets(@RequestParam(value = "bookingId", required = false) String bookingIdParam,
                              HttpSession session,
                              Model model) {

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/login";
        }

        // Validate bookingId parameter: use existing exceptions so GlobalExceptions handles them
        if (bookingIdParam == null || bookingIdParam.trim().isEmpty()) {
            throw new BookingNotFoundException("Booking id is required");
        }

        Integer bookingId;
        try {
            bookingId = Integer.valueOf(bookingIdParam);
        } catch (NumberFormatException nfe) {
            throw new BookingNotFoundException("Invalid booking id");
        }

        Booking booking = bookingService.findById(bookingId);

        if (booking == null || !booking.getUserId().equals(userId)) {
            throw new BookingNotFoundException("Booking not found or access denied");
        }

        // Attach flight to booking so JSP can display flight details
        Flight flight = flightService.findById(booking.getFlightId());
        booking.setFlight(flight);

        List<Ticket> tickets =
                ticketService.getTicketsByBookingId(bookingId);

        model.addAttribute("tickets", tickets);
        model.addAttribute("booking", booking);
        model.addAttribute("userEmail", session.getAttribute("userEmail"));

        return "view-tickets";
    }


    // ================= CANCEL TICKET =================

    /**
     * Executes cancel ticket operation.
     * @param ticketId the ticketId
     * @param bookingId the bookingId
     * @param session the session
     * @return the cancel ticket result
     */
    @PostMapping("/cancelTicket")
    public String cancelTicket(@RequestParam("ticketId") Integer ticketId,
                               @RequestParam("bookingId") Integer bookingId,
                               HttpSession session) {

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/login";
        }

        bookingService.cancelTicket(ticketId);

        return "redirect:/user/viewTickets?bookingId=" + bookingId;
    }

    /**
     * Executes cancel booking operation.
     * @param bookingId the bookingId
     * @param session the session
     * @return the cancel booking result
     */
    @PostMapping("/cancelBooking")
    public String cancelBooking(@RequestParam("bookingId") Integer bookingId,
                                HttpSession session) {

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/login";
        }

        // Optionally verify ownership; BookingService will throw if booking not found
        bookingService.cancelBooking(bookingId);

        return "redirect:/user/myBookings";
    }

}