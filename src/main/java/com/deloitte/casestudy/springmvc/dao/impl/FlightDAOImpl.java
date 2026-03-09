package com.deloitte.casestudy.springmvc.dao.impl;

import com.deloitte.casestudy.springmvc.dao.FlightDAO;
import com.deloitte.casestudy.springmvc.model.Flight;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 * Represents the flight d a o impl class.
 */
@Repository
public class FlightDAOImpl implements FlightDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // ================= LOAD QUERIES =================

    @Value("${flight.insert}")
    private String insertFlightQuery;

    @Value("${flight.findById}")
    private String findByIdQuery;

    @Value("${flight.findByFlightNumber}")
    private String findByFlightNumberQuery;

    @Value("${flight.searchByRoute}")
    private String searchByRouteQuery;


    @Value("${flight.existsByFlightNumber}")
    private String existsByFlightNumberQuery;

    // ================= ROW MAPPER =================

    private final RowMapper<Flight> flightRowMapper = new RowMapper<Flight>() {

        @Override
        public Flight mapRow(ResultSet rs, int rowNum) throws SQLException {

            Flight flight = new Flight();

            flight.setFlightId(rs.getInt("flight_id"));
            flight.setFlightNumber(rs.getString("flight_number"));
            flight.setSource(rs.getString("source"));
            flight.setDestination(rs.getString("destination"));
            flight.setDepartureTime(rs.getTime("departure_time").toLocalTime());
            flight.setArrivalTime(rs.getTime("arrival_time").toLocalTime());
            flight.setTotalSeats(rs.getInt("total_seats"));
            flight.setAvailableSeats(rs.getInt("available_seats"));
            flight.setPrice(rs.getBigDecimal("price"));
            flight.setCreatedAt(rs.getString("created_at"));

            return flight;
        }
    };

    // ================= SAVE =================

    /**
     * Executes save operation.
     * @param flight the flight
     * @return the save result
     */
    public Flight save(Flight flight) {

        jdbcTemplate.update(insertFlightQuery,
                flight.getFlightNumber(),
                flight.getSource(),
                flight.getDestination(),
                flight.getDepartureTime(),
                flight.getArrivalTime(),
                flight.getTotalSeats(),
                flight.getAvailableSeats(),
                flight.getPrice());

        return findByFlightNumber(flight.getFlightNumber());
    }

    // ================= FIND BY ID =================

    /**
     * Executes find by id operation.
     * @param flightId the flightId
     * @return the find by id result
     */
    public Flight findById(Integer flightId) {
        return jdbcTemplate.queryForObject(findByIdQuery, flightRowMapper, flightId);
    }

    // ================= FIND BY FLIGHT NUMBER =================

    /**
     * Executes find by flight number operation.
     * @param flightNumber the flightNumber
     * @return the find by flight number result
     */
    public Flight findByFlightNumber(String flightNumber) {
        return jdbcTemplate.queryForObject(findByFlightNumberQuery, flightRowMapper, flightNumber);
    }

    // ================= SEARCH FLIGHTS =================

    /**
     * Executes find by source and destination operation.
     * @param source the source
     * @param destination the destination
     * @return the find by source and destination result
     */
    public List<Flight> findBySourceAndDestination(String source, String destination) {

        return jdbcTemplate.query(searchByRouteQuery, flightRowMapper, source, destination);
    }

    

    // ================= CHECK FLIGHT NUMBER =================

    /**
     * Executes exists by flight number operation.
     * @param flightNumber the flightNumber
     * @return the exists by flight number result
     */
    public boolean existsByFlightNumber(String flightNumber) {

        Integer count = jdbcTemplate.queryForObject(existsByFlightNumberQuery, Integer.class, flightNumber);

        return count != null && count > 0;
    }
}