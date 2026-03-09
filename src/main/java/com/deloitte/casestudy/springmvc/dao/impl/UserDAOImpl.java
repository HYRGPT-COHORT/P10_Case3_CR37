package com.deloitte.casestudy.springmvc.dao.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.deloitte.casestudy.springmvc.dao.UserDAO;
import com.deloitte.casestudy.springmvc.model.User;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Represents the user d a o impl class.
 */
@Repository
public class UserDAOImpl implements UserDAO {

    private static final Logger logger = LoggerFactory.getLogger(UserDAO.class);

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // ================= LOAD QUERIES =================

    @Value("${user.insert}")
    private String insertUserQuery;

    @Value("${user.findByEmail}")
    private String findByEmailQuery;

    @Value("${user.findByEmailAndPassword}")
    private String loginQuery;

    @Value("${user.findById}")
    private String findByIdQuery;

    @Value("${user.existsByEmail}")
    private String existsByEmailQuery;

    // ================= ROW MAPPER =================

    private final RowMapper<User> userRowMapper = new RowMapper<User>() {

        @Override
        public User mapRow(ResultSet rs, int rowNum) throws SQLException {

            User user = new User();

            user.setUserId(rs.getInt("user_id"));
            user.setEmail(rs.getString("email"));
            user.setPassword(rs.getString("password"));
            user.setRole(rs.getString("role"));
            user.setCreatedAt(rs.getString("created_at"));

            return user;
        }
    };

    // ================= SAVE =================

    /**
     * Executes save operation.
     * @param user the user
     * @return the save result
     */
    public User save(User user) {

        jdbcTemplate.update(insertUserQuery,
                user.getEmail(),
                user.getPassword(),
                user.getRole());

        logger.info("User inserted with email {}", user.getEmail());

        return findByEmail(user.getEmail());
    }

    // ================= FIND BY EMAIL =================

    /**
     * Executes find by email operation.
     * @param email the email
     * @return the find by email result
     */
    public User findByEmail(String email) {
        return jdbcTemplate.queryForObject(findByEmailQuery, userRowMapper, email);
    }

    // ================= LOGIN =================

    /**
     * Executes find by email and password operation.
     * @param email the email
     * @param password the password
     * @return the find by email and password result
     */
    public User findByEmailAndPassword(String email, String password) {
        return jdbcTemplate.queryForObject(loginQuery, userRowMapper, email, password);
    }

    // ================= FIND BY ID =================

    /**
     * Executes find by id operation.
     * @param userId the userId
     * @return the find by id result
     */
    public User findById(Integer userId) {
        return jdbcTemplate.queryForObject(findByIdQuery, userRowMapper, userId);
    }

    // ================= CHECK EMAIL =================

    /**
     * Executes exists by email operation.
     * @param email the email
     * @return the exists by email result
     */
    public boolean existsByEmail(String email) {

        Integer count = jdbcTemplate.queryForObject(existsByEmailQuery, Integer.class, email);

        return count != null && count > 0;
    }
}