package com.deloitte.casestudy.springmvc.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import org.springframework.web.bind.annotation.*;

import com.deloitte.casestudy.springmvc.dto.AddFlightDTO;
import com.deloitte.casestudy.springmvc.dto.AggregatedBookingDTO;
import com.deloitte.casestudy.springmvc.exception.FlightNotFoundException;
import com.deloitte.casestudy.springmvc.service.BookingService;
import com.deloitte.casestudy.springmvc.service.FlightService;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Represents the admin controller class.
 */
@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private FlightService flightService;

    @Autowired
    private BookingService bookingService;

    // ================= ADMIN AUTH CHECK =================

    /**
     * Executes is admin operation.
     * @param session the session
     * @return the is admin result
     */
    private boolean isAdmin(HttpSession session) {

        Integer userId = (Integer) session.getAttribute("userId");
        String role = (String) session.getAttribute("userRole");

        return userId != null && "ADMIN".equals(role);
    }

    // ================= DASHBOARD =================

    /**
     * Executes show dashboard operation.
     * @param session the session
     * @param model the model
     * @return the show dashboard result
     */
    @GetMapping("/dashboard")
    public String showDashboard(HttpSession session, Model model) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        model.addAttribute("userEmail", session.getAttribute("userEmail"));

        return "admin-dashboard";
    }

    // ================= ADD FLIGHT FORM =================

    /**
     * Executes show add flight form operation.
     * @param session the session
     * @param model the model
     * @return the show add flight form result
     */
    @GetMapping("/addFlight")
    public String showAddFlightForm(HttpSession session, Model model) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        model.addAttribute("addFlightDTO", new AddFlightDTO());

        return "add-flight";
    }

    // ================= ADD FLIGHT =================

    /**
     * Executes add flight operation.
     * @param dto the dto
     * @param result the result
     * @param session the session
     * @param model the model
     * @return the add flight result
     */
    @PostMapping("/addFlight")
    public String addFlight(@Valid @ModelAttribute("addFlightDTO") AddFlightDTO dto,
                            BindingResult result,
                            HttpSession session,
                            Model model) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        if (result.hasErrors()) {
            return "add-flight";
        }

        flightService.addFlight(dto);

        model.addAttribute("successMessage", "Flight added successfully");

        model.addAttribute("addFlightDTO", new AddFlightDTO());

        return "add-flight";
    }

    // ================= VIEW BOOKINGS =================

    /**
     * Executes view flights operation.
     * @param session the session
     * @param model the model
     * @return the view flights result
     */
    @GetMapping("/viewFlights")
    public String viewFlights(HttpSession session, Model model) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        List<AggregatedBookingDTO> aggregated = bookingService.getAggregatedBookings();

        List<AggregatedBookingDTO> upcoming = new ArrayList<>();
        List<AggregatedBookingDTO> completed = new ArrayList<>();

        java.time.LocalDate today = java.time.LocalDate.now();
        LocalDateTime now = LocalDateTime.now();

        for (AggregatedBookingDTO agg : aggregated) {
            if (agg.getJourneyDate() == null) {
                continue;
            }

            if (agg.getJourneyDate().isBefore(today)) {
                completed.add(agg);
                continue;
            }

            if (agg.getJourneyDate().isEqual(today)) {
                // for same-day journeys, use arrival time to decide if it's completed
                try {
                    com.deloitte.casestudy.springmvc.model.Flight flight = flightService.findById(agg.getFlightId());
                    if (flight != null && flight.getArrivalTime() != null) {
                        LocalTime arrival = flight.getArrivalTime();
                        LocalDateTime arrivalDateTime = LocalDateTime.of(agg.getJourneyDate(), arrival);
                        if (now.isAfter(arrivalDateTime)) {
                            completed.add(agg);
                        } else {
                            // upcoming today
                            long days = java.time.temporal.ChronoUnit.DAYS.between(today, agg.getJourneyDate());
                            agg.setDaysUntilJourney((int) Math.max(0, days));
                            upcoming.add(agg);
                        }
                        continue;
                    }
                } catch (FlightNotFoundException ex) {
                    // fallback to default behavior below
                }
            }

            // future dates: upcoming
            long days = java.time.temporal.ChronoUnit.DAYS.between(today, agg.getJourneyDate());
            agg.setDaysUntilJourney((int) Math.max(0, days));
            upcoming.add(agg);
        }

        model.addAttribute("upcomingBookings", upcoming);
        model.addAttribute("completedBookings", completed);

        return "view-flights";
    }
}
