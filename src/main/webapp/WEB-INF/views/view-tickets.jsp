<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="common/header.jsp" %>

<div class="row justify-content-center">

    <div class="col-md-10">

        <h2 class="text-center mb-4">Booking Details</h2>

        <c:if test="${not empty successMessage}">
            <div class="alert alert-success text-center">
                ${successMessage}
            </div>
        </c:if>

        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger text-center">
                ${errorMessage}
            </div>
        </c:if>


        <!-- Flight Summary -->
        <div class="card shadow-sm border-0 mb-4">

            <div class="card-body">

                <h5 class="text-primary mb-3">Flight Summary</h5>

                <div class="row text-center">

                    <div class="col-md-3">
                        <small class="text-muted">Flight</small>
                        <div class="fw-semibold">${booking.flight.flightNumber}</div>
                    </div>

                    <div class="col-md-3">
                        <small class="text-muted">Route</small>
                        <div class="fw-semibold">
                            ${booking.flight.source} → ${booking.flight.destination}
                        </div>
                    </div>

                    <div class="col-md-3">
                        <small class="text-muted">Departure</small>
                        <div class="fw-semibold">${booking.flight.departureTime}</div>
                    </div>

                    <div class="col-md-3">
                        <small class="text-muted">Arrival</small>
                        <div class="fw-semibold">${booking.flight.arrivalTime}</div>
                    </div>

                </div>

                <hr>

                <div class="row text-center">

                    <div class="col-md-4">
                        <small class="text-muted">Journey Date</small>
                        <div class="fw-semibold">${booking.journeyDate}</div>
                    </div>

                    <div class="col-md-4">
                        <small class="text-muted">Passengers</small>
                        <div class="fw-semibold">${booking.numberOfPassengers}</div>
                    </div>

                    <div class="col-md-4">
                        <small class="text-muted">Total Amount</small>
                        <div class="fw-semibold text-success">₹ ${booking.totalAmount}</div>
                    </div>

                </div>

            </div>
        </div>


        <!-- Passenger Tickets -->
        <div class="card shadow-sm border-0">

            <div class="card-body">

                <h5 class="mb-3">Passenger Tickets</h5>

                <c:choose>

                    <c:when test="${empty tickets}">
                        <div class="alert alert-info text-center mb-0">
                            No tickets found for this booking.
                        </div>
                    </c:when>

                    <c:otherwise>
                        <div class="row g-3">

                            <c:forEach items="${tickets}" var="ticket" varStatus="status">

                                <div class="col-md-6">
                                    <div class="card border-0 shadow-sm h-100">
                                        <div class="card-header d-flex justify-content-between align-items-center bg-light">
                                            <span class="fw-semibold">Ticket #${status.index + 1}</span>
                                            <c:choose>
                                                <c:when test="${ticket.ticketStatus == 'CONFIRMED'}">
                                                    <span class="badge bg-success">CONFIRMED</span>
                                                </c:when>
                                                <c:otherwise>
                                                    <span class="badge bg-danger">CANCELLED</span>
                                                </c:otherwise>
                                            </c:choose>
                                        </div>

                                        <div class="card-body">
                                            <div class="mb-2"><small class="text-muted">Passenger</small><div class="fw-semibold">${ticket.passengerName}</div></div>
                                            <div class="mb-2"><small class="text-muted">Age / Gender</small><div>${ticket.passengerAge} / ${ticket.passengerGender}</div></div>
                                            <div class="mb-2"><small class="text-muted">Seat</small><div><span class="badge bg-info text-dark">${ticket.seatNumber}</span></div></div>
                                            <hr>
                                            <div class="mb-1"><small class="text-muted">Flight</small><div>${booking.flight.flightNumber}</div></div>
                                            <div class="mb-1"><small class="text-muted">Route</small><div>${booking.flight.source} → ${booking.flight.destination}</div></div>
                                            <div><small class="text-muted">Journey Date</small><div>${booking.journeyDate}</div></div>
                                        </div>
                                    </div>
                                </div>

                            </c:forEach>

                        </div>
                    </c:otherwise>

                </c:choose>

            </div>

        </div>


        <div class="text-center mt-4">

            <a class="btn btn-primary"
               href="<c:url value='/user/myBookings'/>">
                Back to My Bookings
            </a>

        </div>

    </div>

</div>

<%@ include file="common/footer.jsp" %>