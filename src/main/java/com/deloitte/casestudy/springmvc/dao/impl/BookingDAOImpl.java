package com.deloitte.casestudy.springmvc.dao.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;

import org.springframework.stereotype.Repository;

import com.deloitte.casestudy.springmvc.dao.BookingDAO;
import com.deloitte.casestudy.springmvc.model.Booking;
import com.deloitte.casestudy.springmvc.dto.AggregatedBookingDTO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.List;

/**
 * Represents the booking d a o impl class.
 */
@Repository
public class BookingDAOImpl implements BookingDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Value("${booking.insert}")
    private String insertBookingQuery;

    @Value("${booking.findById}")
    private String findByIdQuery;

    @Value("${booking.findByUserId}")
    private String findByUserIdQuery;


    @Value("${booking.updateStatus}")
    private String updateStatusQuery;

    @Value("${booking.delete}")
    private String deleteQuery;

    @Value("${booking.aggregateByFlightAndDate}")
    private String aggregateByFlightAndDateQuery;

    /**
     * Represents the booking row mapper class.
     */
    private static class BookingRowMapper implements RowMapper<Booking> {

        /**
         * Executes map row operation.
         * @param rs the rs
         * @param rowNum the rowNum
         * @return the map row result
         * @throws SQLException if map row fails
         */
        @Override
        public Booking mapRow(ResultSet rs, int rowNum) throws SQLException {

            Booking booking = new Booking();

            booking.setBookingId(rs.getInt("booking_id"));
            booking.setUserId(rs.getInt("user_id"));
            booking.setFlightId(rs.getInt("flight_id"));
            booking.setJourneyDate(rs.getDate("journey_date").toLocalDate());
            booking.setNumberOfPassengers(rs.getInt("number_of_passengers"));
            booking.setTotalAmount(rs.getBigDecimal("total_amount"));
            booking.setBookingStatus(rs.getString("booking_status"));
            booking.setBookingDate(rs.getString("booking_date"));

            return booking;
        }
    }

    /**
     * Executes save operation.
     * @param booking the booking
     * @return the save result
     */
    public Booking save(Booking booking) {

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {

            PreparedStatement ps = connection.prepareStatement(insertBookingQuery, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, booking.getUserId());
            ps.setInt(2, booking.getFlightId());
            ps.setDate(3, java.sql.Date.valueOf(booking.getJourneyDate()));
            ps.setInt(4, booking.getNumberOfPassengers());
            ps.setBigDecimal(5, booking.getTotalAmount());
            ps.setString(6, booking.getBookingStatus());

            return ps;

        }, keyHolder);

        booking.setBookingId(keyHolder.getKey().intValue());

        return booking;
    }

    /**
     * Executes find by id operation.
     * @param bookingId the bookingId
     * @return the find by id result
     */
    public Booking findById(Integer bookingId) {
        return jdbcTemplate.queryForObject(findByIdQuery, new BookingRowMapper(), bookingId);
    }

    /**
     * Executes find by user id operation.
     * @param userId the userId
     * @return the find by user id result
     */
    public List<Booking> findByUserId(Integer userId) {

        return jdbcTemplate.query(findByUserIdQuery, new BookingRowMapper(), userId);
    }


    /**
     * Executes update status operation.
     * @param bookingId the bookingId
     * @param status the status
     */
    public void updateStatus(Integer bookingId, String status) {

        jdbcTemplate.update(updateStatusQuery, status, bookingId);
    }

    /**
     * Executes delete operation.
     * @param bookingId the bookingId
     */
    public void delete(Integer bookingId) {

        jdbcTemplate.update(deleteQuery, bookingId);
    }

    /**
     * Executes find aggregated bookings operation.
     * @return the find aggregated bookings result
     */
    public List<AggregatedBookingDTO> findAggregatedBookings() {

        return jdbcTemplate.query(aggregateByFlightAndDateQuery, (rs, rowNum) -> {

            AggregatedBookingDTO dto = new AggregatedBookingDTO();

            dto.setFlightId(rs.getInt("flight_id"));
            dto.setFlightNumber(rs.getString("flight_number"));
            dto.setSource(rs.getString("source"));
            dto.setDestination(rs.getString("destination"));

            java.sql.Date jd = rs.getDate("journey_date");
            if (jd != null) {
                dto.setJourneyDate(jd.toLocalDate());
            }

            dto.setTotalPassengers(rs.getInt("total_passengers"));
            dto.setTotalBookings(rs.getInt("total_bookings"));
            dto.setTotalRevenue(rs.getBigDecimal("total_revenue"));

            return dto;
        });
    }
}