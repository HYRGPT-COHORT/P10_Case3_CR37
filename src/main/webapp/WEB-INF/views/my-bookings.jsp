<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="common/header.jsp" %>

<div class="row justify-content-center">
    <div class="col-lg-10">
        <h2 class="text-center mb-4">My Bookings</h2>

    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger text-center">${errorMessage}</div>
    </c:if>

    <c:choose>

        <c:when test="${empty bookings}">
            <div class="alert alert-info text-center">
                You don't have any bookings yet.
            </div>
        </c:when>

        <c:otherwise>

            <div class="card shadow-sm border-0">

                <div class="card-body">

                    <div class="table-responsive">

                        <table class="table table-hover align-middle">

                            <thead class="table-dark">
                                <tr>
                                    <th>Booking ID</th>
                                    <th>Flight</th>
                                    <th>Route</th>
                                    <th>Journey Date</th>
                                    <th>Passengers</th>
                                    <th>Amount</th>
                                    <th>Status</th>
                                    <th>Action</th>
                                </tr>
                            </thead>

                            <tbody>

                                <c:forEach items="${bookings}" var="booking">

                                    <tr>

                                        <td>${booking.bookingId}</td>

                                        <td class="fw-semibold">
                                            ${booking.flight.flightNumber}
                                        </td>

                                        <td>
                                            ${booking.flight.source} → ${booking.flight.destination}
                                        </td>

                                        <td>${booking.journeyDate}</td>

                                        <td>${booking.numberOfPassengers}</td>

                                        <td class="text-success fw-semibold">
                                            ₹ ${booking.totalAmount}
                                        </td>

                                        <!-- STATUS -->
                                        <td>

                                            <c:choose>

                                                <c:when test="${booking.bookingStatus eq 'UPCOMING'}">
                                                    <span class="badge bg-primary">UPCOMING</span>
                                                </c:when>

                                                <c:when test="${booking.bookingStatus eq 'COMPLETED'}">
                                                    <span class="badge bg-secondary">COMPLETED</span>
                                                </c:when>

                                                <c:otherwise>
                                                    <span class="badge bg-danger">CANCELLED</span>
                                                </c:otherwise>

                                            </c:choose>

                                        </td>

                                        <!-- ACTION -->
                                        <td>
                                            <div class="d-flex align-items-center gap-2 flex-wrap" aria-label="Booking actions">

                                                <a class="btn btn-sm btn-primary"
                                                   href="<c:url value='/user/viewTickets?bookingId=${booking.bookingId}'/>">
                                                    View Tickets
                                                </a>

                                                <c:choose>
                                                    <c:when test="${booking.bookingStatus eq 'UPCOMING'}">
                                                        <form action="${pageContext.request.contextPath}/user/cancelBooking"
                                                              method="post"
                                                              class="m-0 d-inline"
                                                              onsubmit="return confirm('Cancel this entire booking?');">
                                                            <input type="hidden" name="bookingId" value="${booking.bookingId}" />
                                                            <button type="submit" class="btn btn-sm btn-danger">
                                                                Cancel Booking
                                                            </button>
                                                        </form>
                                                    </c:when>
                                                    <c:when test="${booking.bookingStatus eq 'COMPLETED'}">
                                                        <button class="btn btn-sm btn-outline-secondary" disabled>
                                                            Completed
                                                        </button>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <button class="btn btn-sm btn-outline-secondary" disabled>
                                                            Cancelled
                                                        </button>
                                                    </c:otherwise>
                                                </c:choose>

                                            </div>
                                        </td>

                                    </tr>

                                </c:forEach>

                            </tbody>

                        </table>

                    </div>

                </div>

            </div>

        </c:otherwise>

    </c:choose>

    <div class="text-center mt-4">

        <a class="btn btn-primary"
           href="<c:url value='/user/dashboard'/>">
            Back to Dashboard
        </a>

    </div>

</div>
</div>

<%@ include file="common/footer.jsp" %>