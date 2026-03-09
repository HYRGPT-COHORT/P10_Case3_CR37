<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="common/header.jsp" %>

<div class="row justify-content-center">

    <div class="col-md-6">

        <div class="card shadow-sm border-0 text-center">

            <div class="card-body p-5">

                <!-- Success Icon -->
                <div class="mb-3">
                    <span style="font-size:70px;color:#28a745;">✔</span>
                </div>

                <h2 class="mb-3">Booking Successful!</h2>

                <p class="text-muted">
                    Your flight has been booked successfully.
                </p>

                <h4 class="text-primary my-4">
                    Booking ID: ${bookingId}
                </h4>

                <p class="text-muted mb-4">
                    You can view your tickets and booking details from your dashboard.
                </p>

                <div class="d-grid gap-2">

                    <a href="<c:url value='/user/myBookings'/>"
                       class="btn btn-primary">
                        View My Bookings
                    </a>

                    <a href="<c:url value='/user/dashboard'/>"
                       class="btn btn-outline-secondary">
                        User Dashboard
                    </a>

                </div>

            </div>

        </div>

    </div>

</div>

<%@ include file="common/footer.jsp" %>