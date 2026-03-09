package com.deloitte.casestudy.springmvc.dao;

import org.springframework.stereotype.Repository;

import com.deloitte.casestudy.springmvc.model.Booking;
import com.deloitte.casestudy.springmvc.dto.AggregatedBookingDTO;

import java.util.List;

/**
 * Represents the booking d a o interface.
 */
@Repository
public interface BookingDAO {

	 /**
	  * Executes save operation.
	  * @param booking the booking
	  * @return the save result
	  */
	 Booking save(Booking booking);

	    /**
	     * Executes find by id operation.
	     * @param bookingId the bookingId
	     * @return the find by id result
	     */
	    Booking findById(Integer bookingId);

	    /**
	     * Executes find by user id operation.
	     * @param userId the userId
	     * @return the find by user id result
	     */
	    List<Booking> findByUserId(Integer userId);

		/**
		 * Executes find aggregated bookings operation.
		 * @return the find aggregated bookings result
		 */
		List<AggregatedBookingDTO> findAggregatedBookings();

	    /**
	     * Executes update status operation.
	     * @param bookingId the bookingId
	     * @param status the status
	     */
	    void updateStatus(Integer bookingId, String status);

	    /**
	     * Executes delete operation.
	     * @param bookingId the bookingId
	     */
	    void delete(Integer bookingId);
}