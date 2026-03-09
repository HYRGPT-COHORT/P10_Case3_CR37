package com.deloitte.casestudy.springmvc.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import org.springframework.web.bind.annotation.*;

import com.deloitte.casestudy.springmvc.dao.TicketDAO;
import com.deloitte.casestudy.springmvc.dto.BookingRequestDTO;
import com.deloitte.casestudy.springmvc.dto.PassengerDTO;
import com.deloitte.casestudy.springmvc.model.Booking;
import com.deloitte.casestudy.springmvc.model.Flight;
import com.deloitte.casestudy.springmvc.service.BookingService;
import com.deloitte.casestudy.springmvc.service.FlightService;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents the booking controller class.
 */
@Controller
@RequestMapping("/booking")
public class BookingController {

    private static final Logger logger = LoggerFactory.getLogger(BookingController.class);

    @Autowired
    private FlightService flightService;

    @Autowired
    private BookingService bookingService;

    @Autowired
    private TicketDAO ticketDAO;

    /* ================= SHOW BOOKING FORM ================= */

    /**
     * Executes show booking form operation.
     * @param flightId the flightId
     * @param session the session
     * @param model the model
     * @return the show booking form result
     */
    @GetMapping("/book")
    public String showBookingForm(@RequestParam("flightId") Integer flightId,
                                  @RequestParam(value = "journeyDate", required = false) String journeyDateStr,
                                  HttpSession session,
                                  Model model) {

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            session.setAttribute("redirectAfterLogin", "/booking/book?flightId=" + flightId);
            return "redirect:/login";
        }

        Flight flight = flightService.findById(flightId);

        Booking booking = new Booking();
        booking.setFlightId(flightId);
        booking.setUserId(userId);

        model.addAttribute("booking", booking);
        model.addAttribute("flight", flight);
        model.addAttribute("minDate", LocalDate.now().toString());

        // note: availability is per-date; initial UI will ask user to select a date
        if (journeyDateStr != null && !journeyDateStr.trim().isEmpty()) {
            try {
                booking.setJourneyDate(java.time.LocalDate.parse(journeyDateStr));
            } catch (Exception ex) {
                // ignore parse errors and keep empty journey date
            }
        }

        setAvailableOnDateMessage(model, flight, booking.getJourneyDate());

        return "booking-form";
    }

    /* ================= PROCESS BOOKING ================= */

    /**
     * Executes process booking form operation.
     * @param booking the booking
     * @param result the result
     * @param session the session
     * @param model the model
     * @return the process booking form result
     */
    @PostMapping("/book")
    public String processBookingForm(@Valid @ModelAttribute("booking") Booking booking,
                                     BindingResult result,
                                     HttpSession session,
                                     Model model) {

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/login";
        }

        Flight flight = flightService.findById(booking.getFlightId());
        model.addAttribute("flight", flight);

        if (result.hasErrors()) {

            logger.info("Validation errors {}", result.getAllErrors());

            model.addAttribute("minDate", LocalDate.now().toString());
            setAvailableOnDateMessage(model, flight, booking.getJourneyDate());
            return "booking-form";
        }

        /* ===== Journey Date Validation ===== */

        LocalDate journeyDate = (booking.getJourneyDate());
        LocalDateTime now = LocalDateTime.now();

        LocalDateTime departureDateTime =
                LocalDateTime.of(
                        journeyDate, (flight.getDepartureTime()));

        if (departureDateTime.isBefore(now)) {

            model.addAttribute("errorMessage",
                    "This flight has already departed. Please select a future date.");

            model.addAttribute("minDate", LocalDate.now().toString());
            setAvailableOnDateMessage(model, flight, booking.getJourneyDate());

            return "booking-form";
        }

        /* ===== Seat Availability Check (per-date) ===== */

        if (!flightService.checkSeatAvailability(
            booking.getFlightId(),
            booking.getNumberOfPassengers(),
            booking.getJourneyDate())) {

            model.addAttribute("errorMessage",
                "Not enough seats available for " + booking.getJourneyDate());

            model.addAttribute("minDate", LocalDate.now().toString());
            setAvailableOnDateMessage(model, flight, booking.getJourneyDate());
            return "booking-form";
        }

        session.setAttribute("bookingData", booking);
        session.setAttribute("currentPassengerIndex", 0);
        session.setAttribute("passengers", new ArrayList<PassengerDTO>());

        return "redirect:/booking/addPassenger";
    }

    /**
     * Executes check availability operation.
     * @param flightIdStr the flightIdStr
     * @param journeyDateStr the journeyDateStr
     * @return the check availability result
     */
    @GetMapping(value = "/availability", produces = "text/plain;charset=UTF-8")
    @ResponseBody
    public String checkAvailability(@RequestParam(value = "flightId", required = false) String flightIdStr,
                                    @RequestParam(value = "journeyDate", required = false) String journeyDateStr) {

        if (flightIdStr == null || flightIdStr.trim().isEmpty() || journeyDateStr == null || journeyDateStr.trim().isEmpty()) {
            throw new IllegalArgumentException("Missing parameters");
        }

        Integer flightId = Integer.valueOf(flightIdStr);
        java.time.LocalDate journeyDate = java.time.LocalDate.parse(journeyDateStr);

        Flight flight = flightService.findById(flightId);

        int confirmed = ticketDAO.countConfirmedTicketsByFlightAndDate(flightId, journeyDate);
        int availableOnDate = Math.max(0, flight.getTotalSeats() - confirmed);

        return "OK|" + availableOnDate + "|" + flight.getTotalSeats();
    }

    private void setAvailableOnDateMessage(Model model, Flight flight, LocalDate journeyDate) {
        String availableMsg = "Select journey date to check availability";

        if (journeyDate != null) {
            LocalDateTime departureDateTime = LocalDateTime.of(journeyDate, flight.getDepartureTime());
            if (departureDateTime.isBefore(LocalDateTime.now())) {
                availableMsg = "This flight has already departed for selected date.";
            } else {
                int confirmed = ticketDAO.countConfirmedTicketsByFlightAndDate(flight.getFlightId(), journeyDate);
                int availableOnDate = Math.max(0, flight.getTotalSeats() - confirmed);
                availableMsg = "Available: " + availableOnDate + " / " + flight.getTotalSeats();
            }
        }

        model.addAttribute("availableOnDateMessage", availableMsg);
    }

    /* ================= ADD PASSENGER PAGE ================= */

    /**
     * Executes show add passenger form operation.
     * @param session the session
     * @param model the model
     * @return the show add passenger form result
     */
    @GetMapping("/addPassenger")
    public String showAddPassengerForm(HttpSession session, Model model) {

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/login";
        }

        Booking bookingData = (Booking) session.getAttribute("bookingData");

        if (bookingData == null) {
            return "redirect:/";
        }

        Integer currentIndex =
                (Integer) session.getAttribute("currentPassengerIndex");

        // SAFETY CHECK
        if (currentIndex == null) {
            currentIndex = 0;
            session.setAttribute("currentPassengerIndex", currentIndex);
        }

        Flight flight = flightService.findById(bookingData.getFlightId());

        model.addAttribute("passenger", new PassengerDTO());
        model.addAttribute("passengerNumber", currentIndex + 1);
        model.addAttribute("totalPassengers", bookingData.getNumberOfPassengers());
        model.addAttribute("flight", flight);
        model.addAttribute("booking", bookingData);

        return "add-passenger";
    }

    /* ================= PROCESS PASSENGER ================= */

    /**
     * Executes process add passenger operation.
     * @param passenger the passenger
     * @param result the result
     * @param session the session
     * @param model the model
     * @return the process add passenger result
     */
    @PostMapping("/addPassenger")
    public String processAddPassenger(@Valid @ModelAttribute("passenger") PassengerDTO passenger,
                                      BindingResult result,
                                      HttpSession session,
                                      Model model) {

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/login";
        }

        Booking bookingData = (Booking) session.getAttribute("bookingData");
        Integer currentIndex = (Integer) session.getAttribute("currentPassengerIndex");

        @SuppressWarnings("unchecked")
		List<PassengerDTO> passengers =
                (List<PassengerDTO>) session.getAttribute("passengers");

        if (bookingData == null || currentIndex == null || passengers == null) {
            return "redirect:/";
        }

        Flight flight = flightService.findById(bookingData.getFlightId());

        if (result.hasErrors()) {

            model.addAttribute("passengerNumber", currentIndex + 1);
            model.addAttribute("totalPassengers", bookingData.getNumberOfPassengers());
            model.addAttribute("flight", flight);
            model.addAttribute("booking", bookingData);

            return "add-passenger";
        }

        passengers.add(passenger);

        currentIndex++;

        session.setAttribute("currentPassengerIndex", currentIndex);

        if (currentIndex < bookingData.getNumberOfPassengers()) {

            return "redirect:/booking/addPassenger";

        } else {

            return "redirect:/booking/confirm";
        }
    }

    /* ================= CONFIRM PAGE ================= */

    /**
     * Executes show confirm page operation.
     * @param session the session
     * @param model the model
     * @return the show confirm page result
     */
    @GetMapping("/confirm")
    public String showConfirmPage(HttpSession session, Model model) {

        Booking bookingData = (Booking) session.getAttribute("bookingData");

        @SuppressWarnings("unchecked")
		List<PassengerDTO> passengers =
                (List<PassengerDTO>) session.getAttribute("passengers");

        if (bookingData == null || passengers == null) {
            return "redirect:/";
        }

        Flight flight = flightService.findById(bookingData.getFlightId());

        model.addAttribute("booking", bookingData);
        model.addAttribute("passengers", passengers);
        model.addAttribute("flight", flight);

        return "booking-confirmation";
    }

    /* ================= COMPLETE BOOKING ================= */

    /**
     * Executes complete booking operation.
     * @param session the session
     * @param model the model
     * @return the complete booking result
     */
    @SuppressWarnings("unchecked")
	@PostMapping("/completeBooking")
    public String completeBooking(HttpSession session, Model model) {

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/login";
        }

        Booking bookingData = (Booking) session.getAttribute("bookingData");

        List<PassengerDTO> passengers =
                (List<PassengerDTO>) session.getAttribute("passengers");

        if (bookingData == null || passengers == null) {
            return "redirect:/";
        }

        BookingRequestDTO dto = new BookingRequestDTO();

        dto.setUserId(bookingData.getUserId());
        dto.setFlightId(bookingData.getFlightId());
        dto.setJourneyDate(bookingData.getJourneyDate());
        dto.setNumberOfPassengers(bookingData.getNumberOfPassengers());

        List<PassengerDTO> passengerList = new ArrayList<>();

        for (PassengerDTO passenger : passengers) {

            PassengerDTO p = new PassengerDTO();

            p.setPassengerName(passenger.getPassengerName());
            p.setPassengerAge(passenger.getPassengerAge());
            p.setPassengerGender(passenger.getPassengerGender());

            passengerList.add(p);
        }

        dto.setPassengers(passengerList);

        Booking savedBooking = bookingService.createBooking(dto);

        session.removeAttribute("bookingData");
        session.removeAttribute("passengers");
        session.removeAttribute("currentPassengerIndex");

        model.addAttribute("bookingId", savedBooking.getBookingId());
        model.addAttribute("successMessage", "Booking completed successfully");

        return "booking-success";
    }
}
