package com.deloitte.casestudy.springmvc.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.deloitte.casestudy.springmvc.dto.BookingRequestDTO;
import com.deloitte.casestudy.springmvc.model.Booking;
import com.deloitte.casestudy.springmvc.dto.AggregatedBookingDTO;

/**
 * Represents the booking service interface.
 */
@Service
public interface BookingService {

	/**
	 * Executes create booking operation.
	 * @param dto the dto
	 * @return the create booking result
	 */
	Booking createBooking(BookingRequestDTO dto);

    /**
     * Executes find by id operation.
     * @param bookingId the bookingId
     * @return the find by id result
     */
    Booking findById(Integer bookingId);

    /**
     * Executes get bookings by user id operation.
     * @param userId the userId
     * @return the get bookings by user id result
     */
    List<Booking> getBookingsByUserId(Integer userId);

  

    /**
     * Executes get aggregated bookings operation.
     * @return the get aggregated bookings result
     */
    List<AggregatedBookingDTO> getAggregatedBookings();

    /**
     * Executes cancel ticket operation.
     * @param ticketId the ticketId
     */
    void cancelTicket(Integer ticketId);
    
    /**
     * Executes cancel booking operation.
     * @param bookingId the bookingId
     */
    void cancelBooking(Integer bookingId);
}