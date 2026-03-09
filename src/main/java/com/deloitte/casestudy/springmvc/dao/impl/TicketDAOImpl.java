package com.deloitte.casestudy.springmvc.dao.impl;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;

import org.springframework.stereotype.Repository;

import com.deloitte.casestudy.springmvc.dao.TicketDAO;
import com.deloitte.casestudy.springmvc.model.Ticket;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.List;

/**
 * Represents the ticket d a o impl class.
 */
@Repository
public class TicketDAOImpl implements TicketDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Value("${ticket.insert}")
    private String insertTicketQuery;

    @Value("${ticket.findById}")
    private String findByIdQuery;

    @Value("${ticket.findByBookingId}")
    private String findByBookingIdQuery;

    @Value("${ticket.updateStatus}")
    private String updateStatusQuery;

    @Value("${ticket.delete}")
    private String deleteQuery;

    @Value("${ticket.countConfirmed}")
    private String countConfirmedQuery;
    
    @Value("${ticket.countConfirmedByFlightAndDate}")
    private String countConfirmedByFlightAndDateQuery;

    /**
     * Represents the ticket row mapper class.
     */
    private static class TicketRowMapper implements RowMapper<Ticket> {

        /**
         * Executes map row operation.
         * @param rs the rs
         * @param rowNum the rowNum
         * @return the map row result
         * @throws SQLException if map row fails
         */
        @Override
        public Ticket mapRow(ResultSet rs, int rowNum) throws SQLException {

            Ticket ticket = new Ticket();

            ticket.setTicketId(rs.getInt("ticket_id"));
            ticket.setBookingId(rs.getInt("booking_id"));
            ticket.setPassengerName(rs.getString("passenger_name"));
            ticket.setPassengerAge(rs.getInt("passenger_age"));
            ticket.setPassengerGender(rs.getString("passenger_gender"));
            ticket.setSeatNumber(rs.getString("seat_number"));
            ticket.setTicketStatus(rs.getString("ticket_status"));
            ticket.setCreatedAt(rs.getString("created_at"));

            return ticket;
        }
    }

    /**
     * Executes save operation.
     * @param ticket the ticket
     * @return the save result
     */
    public Ticket save(Ticket ticket) {

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {

            PreparedStatement ps = connection.prepareStatement(insertTicketQuery, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, ticket.getBookingId());
            ps.setString(2, ticket.getPassengerName());
            ps.setInt(3, ticket.getPassengerAge());
            ps.setString(4, ticket.getPassengerGender());
            ps.setString(5, ticket.getSeatNumber());
            ps.setString(6, ticket.getTicketStatus());

            return ps;

        }, keyHolder);

        ticket.setTicketId(keyHolder.getKey().intValue());

        return ticket;
    }

    /**
     * Executes find by id operation.
     * @param ticketId the ticketId
     * @return the find by id result
     */
    public Ticket findById(Integer ticketId) {
        return jdbcTemplate.queryForObject(findByIdQuery, new TicketRowMapper(), ticketId);
    }

    /**
     * Executes find by booking id operation.
     * @param bookingId the bookingId
     * @return the find by booking id result
     */
    public List<Ticket> findByBookingId(Integer bookingId) {

        return jdbcTemplate.query(findByBookingIdQuery, new TicketRowMapper(), bookingId);
    }

    /**
     * Executes update status operation.
     * @param ticketId the ticketId
     * @param status the status
     */
    public void updateStatus(Integer ticketId, String status) {

        jdbcTemplate.update(updateStatusQuery, status, ticketId);
    }

    /**
     * Executes delete operation.
     * @param ticketId the ticketId
     */
    public void delete(Integer ticketId) {

        jdbcTemplate.update(deleteQuery, ticketId);
    }

    /**
     * Executes count confirmed tickets by booking id operation.
     * @param bookingId the bookingId
     * @return the count confirmed tickets by booking id result
     */
    public int countConfirmedTicketsByBookingId(Integer bookingId) {

        Integer count = jdbcTemplate.queryForObject(countConfirmedQuery, Integer.class, bookingId);

        return count != null ? count : 0;
    }

    /**
     * Executes count confirmed tickets by flight and date operation.
     * @param flightId the flightId
     * @param journeyDate the journeyDate
     * @return the count confirmed tickets by flight and date result
     */
    public int countConfirmedTicketsByFlightAndDate(Integer flightId, java.time.LocalDate journeyDate) {

        Integer count = jdbcTemplate.queryForObject(countConfirmedByFlightAndDateQuery, Integer.class, flightId, java.sql.Date.valueOf(journeyDate));

        return count != null ? count : 0;
    }
}