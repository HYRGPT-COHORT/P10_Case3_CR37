<%@ page contentType="text/html;charset=UTF-8" language="java" import="java.time.LocalDate,java.time.temporal.ChronoUnit,java.util.List" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="common/header.jsp" %>

<div class="row justify-content-center">
    <div class="col-lg-11">

        <div class="text-center mb-4">
            <h2 class="fw-bold text-white">Flight Bookings</h2>
            <p class="text-light">Monitor upcoming and completed journeys</p>
        </div>

        <div class="card shadow-lg border-0">
            <div class="card-body">

                <!-- Tabs -->
                <ul class="nav nav-tabs mb-3" id="flightTabs" role="tablist">
                    <li class="nav-item" role="presentation">
                        <button class="nav-link active" data-bs-toggle="tab" data-bs-target="#upcoming" type="button">Upcoming Journeys</button>
                    </li>
                    <li class="nav-item" role="presentation">
                        <button class="nav-link" data-bs-toggle="tab" data-bs-target="#completed" type="button">Completed Journeys</button>
                    </li>
                </ul>

                <div class="tab-content">

                    <!-- Upcoming -->
                    <div class="tab-pane fade show active" id="upcoming">
                        <c:choose>
                            <c:when test="${empty upcomingBookings}">
                                <div class="text-center text-muted p-4">No upcoming journeys found.</div>
                            </c:when>
                            <c:otherwise>
                                <div class="table-responsive">
                                    <table class="table table-hover align-middle">
                                        <thead class="table-dark">
                                            <tr>
                                                <th>Flight</th>
                                                <th>Route</th>
                                                <th>Journey Date</th>
                                                <th>Total Passengers</th>
                                                <th>Total Bookings</th>
                                                <th>Total Revenue</th>
                                                <th>Days Until Journey</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <c:forEach items="${upcomingBookings}" var="booking">
                                                <tr>
                                                    <td class="fw-semibold">${booking.flightNumber}</td>
                                                    <td>${booking.source} → ${booking.destination}</td>
                                                    <td>${booking.journeyDate}</td>
                                                    <td>${booking.totalPassengers}</td>
                                                    <td>${booking.totalBookings}</td>
                                                    <td class="text-success">₹ ${booking.totalRevenue}</td>
                                                    <td>${booking.daysUntilJourney}</td>
                                                </tr>
                                            </c:forEach>
                                        </tbody>
                                    </table>
                                </div>
                            </c:otherwise>
                        </c:choose>
                    </div>

                    <!-- Completed -->
                    <div class="tab-pane fade" id="completed">
                        <c:choose>
                            <c:when test="${empty completedBookings}">
                                <div class="text-center text-muted p-4">No completed journeys found.</div>
                            </c:when>
                            <c:otherwise>
                                <div class="table-responsive">
                                    <table class="table table-hover align-middle">
                                        <thead class="table-dark">
                                            <tr>
                                                <th>Flight</th>
                                                <th>Route</th>
                                                <th>Journey Date</th>
                                                <th>Total Passengers</th>
                                                <th>Total Bookings</th>
                                                <th>Total Revenue</th>
                                                <th>Status</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <c:forEach items="${completedBookings}" var="booking">
                                                <tr>
                                                    <td class="fw-semibold">${booking.flightNumber}</td>
                                                    <td>${booking.source} → ${booking.destination}</td>
                                                    <td>${booking.journeyDate}</td>
                                                    <td>${booking.totalPassengers}</td>
                                                    <td>${booking.totalBookings}</td>
                                                    <td class="text-success">₹ ${booking.totalRevenue}</td>
                                                    <td>Complete</td>
                                                </tr>
                                            </c:forEach>
                                        </tbody>
                                    </table>
                                </div>
                            </c:otherwise>
                        </c:choose>
                    </div>

                </div>

            </div>
        </div>

        <div class="text-center mt-4">

            <a class="btn btn-primary" href="<c:url value='/admin/dashboard'/>">Back to Dashboard</a>

        </div>

    </div>
</div>

<%@ include file="common/footer.jsp" %>
