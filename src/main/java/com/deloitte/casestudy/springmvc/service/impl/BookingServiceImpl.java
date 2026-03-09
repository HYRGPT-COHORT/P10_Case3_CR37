package com.deloitte.casestudy.springmvc.service.impl;

import com.deloitte.casestudy.springmvc.dao.BookingDAO;
import com.deloitte.casestudy.springmvc.dao.FlightDAO;
import com.deloitte.casestudy.springmvc.dao.TicketDAO;
import com.deloitte.casestudy.springmvc.dto.AggregatedBookingDTO;
import com.deloitte.casestudy.springmvc.dto.BookingRequestDTO;
import com.deloitte.casestudy.springmvc.dto.PassengerDTO;
import com.deloitte.casestudy.springmvc.model.Booking;
import com.deloitte.casestudy.springmvc.model.Flight;
import com.deloitte.casestudy.springmvc.model.Ticket;
import com.deloitte.casestudy.springmvc.service.BookingService;
import com.deloitte.casestudy.springmvc.exception.BookingNotFoundException;
import com.deloitte.casestudy.springmvc.exception.FlightNotFoundException;
import com.deloitte.casestudy.springmvc.exception.InvalidBookingException;
import com.deloitte.casestudy.springmvc.exception.TicketNotFoundException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

/**
 * Represents the booking service impl class.
 */
@Service
public class BookingServiceImpl implements BookingService {

    private static final Logger logger =
            LoggerFactory.getLogger(BookingService.class);

    @Autowired
    private BookingDAO bookingDAO;

    @Autowired
    private FlightDAO flightDAO;

    @Autowired
    private TicketDAO ticketDAO;




    /**
     * Executes create booking operation.
     * @param dto the dto
     * @return the create booking result
     */
    @Transactional
    public Booking createBooking(BookingRequestDTO dto) {

        logger.info(
                "Creating booking for user {} flight {}",
                dto.getUserId(),
                dto.getFlightId()
        );

        Flight flight = flightDAO.findById(dto.getFlightId());

        if (flight == null) {
            throw new FlightNotFoundException("Flight not found");
        }

        // Compute availability per journey date (flight runs daily)
        int confirmedOnDate = ticketDAO.countConfirmedTicketsByFlightAndDate(flight.getFlightId(), dto.getJourneyDate());
        int availableOnDate = flight.getTotalSeats() - confirmedOnDate;

        if (availableOnDate < dto.getNumberOfPassengers()) {
            throw new InvalidBookingException(
                "Not enough seats available for " + dto.getJourneyDate() + ". Available seats: "
                    + availableOnDate
            );
        }

        Booking booking = new Booking();

        booking.setUserId(dto.getUserId());
        booking.setFlightId(dto.getFlightId());
        booking.setJourneyDate(dto.getJourneyDate());
        booking.setNumberOfPassengers(dto.getNumberOfPassengers());

        BigDecimal totalAmount =
                flight.getPrice().multiply(
                        new BigDecimal(dto.getNumberOfPassengers())
                );

        booking.setTotalAmount(totalAmount);

        Booking savedBooking = bookingDAO.save(booking);

        logger.info(
                "Booking created with ID {}",
                savedBooking.getBookingId()
        );

        int index = 0;
        int baseBooked = ticketDAO.countConfirmedTicketsByFlightAndDate(flight.getFlightId(), dto.getJourneyDate());

        for (PassengerDTO passenger : dto.getPassengers()) {

            Ticket ticket = new Ticket();

            ticket.setBookingId(savedBooking.getBookingId());
            ticket.setPassengerName(passenger.getPassengerName());
            ticket.setPassengerGender(passenger.getPassengerGender());
            ticket.setPassengerAge(passenger.getPassengerAge());
            ticket.setSeatNumber(generateSeatNumber(flight, baseBooked, index));
            ticket.setTicketStatus("CONFIRMED");

            ticketDAO.save(ticket);

            index++;
        }

        // Do not modify global flight.availableSeats; availability is per-journey date.

        return savedBooking;
    }


    /**
     * Executes find by id operation.
     * @param bookingId the bookingId
     * @return the find by id result
     */
    public Booking findById(Integer bookingId) {

        Booking booking = bookingDAO.findById(bookingId);

        if (booking != null) {

            Flight flight = flightDAO.findById(booking.getFlightId());
            booking.setFlight(flight);

            if (flight != null) {

                // DO NOT override cancelled bookings
                if ("CANCELLED".equalsIgnoreCase(booking.getBookingStatus())) {
                    return booking;
                }

                LocalDate journeyDate = booking.getJourneyDate();
                LocalTime departureTime = flight.getDepartureTime();

                LocalDateTime departureDateTime =
                        LocalDateTime.of(journeyDate, departureTime);

                LocalDateTime now = LocalDateTime.now();

                if (departureDateTime.isAfter(now)) {
                    booking.setBookingStatus("UPCOMING");
                } else {
                    booking.setBookingStatus("COMPLETED");
                }
            }
        }

        return booking;
    }


    /**
     * Executes get bookings by user id operation.
     * @param userId the userId
     * @return the get bookings by user id result
     */
    public List<Booking> getBookingsByUserId(Integer userId) {

        logger.info(
                "Fetching bookings for user ID: {}",
                userId
        );

        List<Booking> bookings =
                bookingDAO.findByUserId(userId);

        LocalDateTime now = LocalDateTime.now();

        for (Booking booking : bookings) {

            Flight flight =
                    flightDAO.findById(booking.getFlightId());

            booking.setFlight(flight);

            if (flight != null) {

                // If booking already cancelled, do not overwrite it
                if ("CANCELLED".equalsIgnoreCase(booking.getBookingStatus())) {
                    continue;
                }

                LocalDate journeyDate = booking.getJourneyDate();
                LocalTime arrivalTime = flight.getArrivalTime();

                LocalDateTime arrivalDateTime =
                        LocalDateTime.of(journeyDate, arrivalTime);

                if (arrivalDateTime.isBefore(now)) {
                    booking.setBookingStatus("COMPLETED");
                } else {
                    booking.setBookingStatus("UPCOMING");
                }
            }
        }

        return bookings;
    }


    /**
     * Executes get aggregated bookings operation.
     * @return the get aggregated bookings result
     */
    @Override
    public List<AggregatedBookingDTO> getAggregatedBookings() {

        List<AggregatedBookingDTO> list = bookingDAO.findAggregatedBookings();

        java.time.LocalDate today = java.time.LocalDate.now();

        for (AggregatedBookingDTO agg : list) {
            if (agg.getJourneyDate() != null) {
                long days = java.time.temporal.ChronoUnit.DAYS.between(today, agg.getJourneyDate());
                agg.setDaysUntilJourney((int) Math.max(0, days));
            } else {
                agg.setDaysUntilJourney(0);
            }
        }

        return list;
    }

    /**
     * Executes cancel ticket operation.
     * @param ticketId the ticketId
     */
    @Transactional
    public void cancelTicket(Integer ticketId) {

        logger.info(
                "Cancelling ticket ID: {}",
                ticketId
        );

        Ticket ticket = ticketDAO.findById(ticketId);

        if (ticket == null) {
            throw new TicketNotFoundException("Ticket not found");
        }

        if (!"CONFIRMED".equals(ticket.getTicketStatus())) {
            throw new InvalidBookingException(
                    "Ticket is already cancelled"
            );
        }

        ticketDAO.updateStatus(ticketId, "CANCELLED");

        Booking booking =
                bookingDAO.findById(ticket.getBookingId());

        Flight flight =
                flightDAO.findById(booking.getFlightId());

        // For daily-run flights, we do not modify global available seats here.

        int confirmedTickets =
                ticketDAO.countConfirmedTicketsByBookingId(
                        booking.getBookingId()
                );

        if (confirmedTickets == 0) {

            bookingDAO.updateStatus(
                    booking.getBookingId(),
                    "CANCELLED"
            );
        }

        logger.info(
                "Ticket cancelled successfully. Released seat for flight ID: {}",
                flight.getFlightId()
        );
    }

    /**
     * Executes cancel booking operation.
     * @param bookingId the bookingId
     */
    @Transactional
    public void cancelBooking(Integer bookingId) {

        logger.info("Cancelling entire booking ID: {}", bookingId);

        Booking booking = bookingDAO.findById(bookingId);

        if (booking == null) {
            throw new BookingNotFoundException("Booking not found");
        }

        if ("CANCELLED".equalsIgnoreCase(booking.getBookingStatus())) {
            throw new InvalidBookingException("Booking is already cancelled");
        }

        List<Ticket> tickets = ticketDAO.findByBookingId(bookingId);

        int cancelledCount = 0;

        for (Ticket ticket : tickets) {

            if ("CONFIRMED".equalsIgnoreCase(ticket.getTicketStatus())) {
                ticketDAO.updateStatus(ticket.getTicketId(), "CANCELLED");
                cancelledCount++;
            }
        }

        if (cancelledCount > 0) {

            // Do not update global available seats for per-date cancellation.

        }

        bookingDAO.updateStatus(bookingId, "CANCELLED");

        logger.info("Booking {} cancelled, released {} seats", bookingId, cancelledCount);
    }


    /**
     * Executes generate seat number operation.
     * @param flight the flight
     * @param baseBooked the baseBooked
     * @param index the index
     * @return the generate seat number result
     */
    private String generateSeatNumber(Flight flight, int baseBooked, int index) {

        int totalSeats = flight.getTotalSeats();

        int bookedSeats = baseBooked; // confirmed seats for this journey date

        int seatNumber = bookedSeats + index + 1;

        if (seatNumber > totalSeats) {
            seatNumber = ((seatNumber - 1) % totalSeats) + 1;
        }

        return String.format("%02d", seatNumber);
    }
}