package com.deloitte.casestudy.springmvc.model;

/**
 * Represents the ticket class.
 */
public class Ticket {

    private Integer ticketId;
    private Integer bookingId;

    private String passengerName;
    private Integer passengerAge;
    private String passengerGender;

    private String seatNumber;
    private String ticketStatus;
    private String createdAt;

    // For join / UI display
    private Booking booking;

    /**
     * Creates a new instance.
     */
    public Ticket() {
        this.ticketStatus = "CONFIRMED";
    }

    /**
     * Creates a new instance.
     * @param ticketId the ticketId
     * @param bookingId the bookingId
     * @param passengerName the passengerName
     * @param passengerAge the passengerAge
     * @param passengerGender the passengerGender
     * @param seatNumber the seatNumber
     * @param ticketStatus the ticketStatus
     */
    public Ticket(Integer ticketId, Integer bookingId, String passengerName,
                  Integer passengerAge, String passengerGender,
                  String seatNumber, String ticketStatus) {

        this.ticketId = ticketId;
        this.bookingId = bookingId;
        this.passengerName = passengerName;
        this.passengerAge = passengerAge;
        this.passengerGender = passengerGender;
        this.seatNumber = seatNumber;
        this.ticketStatus = ticketStatus;
    }

    /**
     * Executes get ticket id operation.
     * @return the get ticket id result
     */
    public Integer getTicketId() {
        return ticketId;
    }

    /**
     * Executes set ticket id operation.
     * @param ticketId the ticketId
     */
    public void setTicketId(Integer ticketId) {
        this.ticketId = ticketId;
    }

    /**
     * Executes get booking id operation.
     * @return the get booking id result
     */
    public Integer getBookingId() {
        return bookingId;
    }

    /**
     * Executes set booking id operation.
     * @param bookingId the bookingId
     */
    public void setBookingId(Integer bookingId) {
        this.bookingId = bookingId;
    }

    /**
     * Executes get passenger name operation.
     * @return the get passenger name result
     */
    public String getPassengerName() {
        return passengerName;
    }

    /**
     * Executes set passenger name operation.
     * @param passengerName the passengerName
     */
    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    /**
     * Executes get passenger age operation.
     * @return the get passenger age result
     */
    public Integer getPassengerAge() {
        return passengerAge;
    }

    /**
     * Executes set passenger age operation.
     * @param passengerAge the passengerAge
     */
    public void setPassengerAge(Integer passengerAge) {
        this.passengerAge = passengerAge;
    }

    /**
     * Executes get passenger gender operation.
     * @return the get passenger gender result
     */
    public String getPassengerGender() {
        return passengerGender;
    }

    /**
     * Executes set passenger gender operation.
     * @param passengerGender the passengerGender
     */
    public void setPassengerGender(String passengerGender) {
        this.passengerGender = passengerGender;
    }

    /**
     * Executes get seat number operation.
     * @return the get seat number result
     */
    public String getSeatNumber() {
        return seatNumber;
    }

    /**
     * Executes set seat number operation.
     * @param seatNumber the seatNumber
     */
    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    /**
     * Executes get ticket status operation.
     * @return the get ticket status result
     */
    public String getTicketStatus() {
        return ticketStatus;
    }

    /**
     * Executes set ticket status operation.
     * @param ticketStatus the ticketStatus
     */
    public void setTicketStatus(String ticketStatus) {
        this.ticketStatus = ticketStatus;
    }

    /**
     * Executes get created at operation.
     * @return the get created at result
     */
    public String getCreatedAt() {
        return createdAt;
    }

    /**
     * Executes set created at operation.
     * @param createdAt the createdAt
     */
    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    /**
     * Executes get booking operation.
     * @return the get booking result
     */
    public Booking getBooking() {
        return booking;
    }

    /**
     * Executes set booking operation.
     * @param booking the booking
     */
    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    /**
     * Executes to string operation.
     * @return the to string result
     */
    @Override
    public String toString() {
        return "Ticket{" +
                "ticketId=" + ticketId +
                ", bookingId=" + bookingId +
                ", passengerName='" + passengerName + '\'' +
                ", passengerAge=" + passengerAge +
                ", passengerGender='" + passengerGender + '\'' +
                ", seatNumber='" + seatNumber + '\'' +
                ", ticketStatus='" + ticketStatus + '\'' +
                '}';
    }
}
