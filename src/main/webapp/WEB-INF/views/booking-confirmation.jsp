<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="common/header.jsp" %>

<div class="row justify-content-center">

    <div class="col-md-8">

        <h2 class="text-center mb-4">Confirm Your Booking</h2>

        <!-- Flight Summary -->
        <div class="card shadow-sm border-0 mb-4">

            <div class="card-body">

                <h5 class="text-primary mb-3">Flight Details</h5>

                <div class="row text-center">

                    <div class="col-md-4">
                        <small class="text-muted">Flight</small>
                        <div class="fw-semibold">
                            ${flight.flightNumber}
                        </div>
                    </div>

                    <div class="col-md-4">
                        <small class="text-muted">Route</small>
                        <div class="fw-semibold">
                            ${flight.source} → ${flight.destination}
                        </div>
                    </div>

                    <div class="col-md-4">
                        <small class="text-muted">Journey Date</small>
                        <div class="fw-semibold">
                            ${booking.journeyDate}
                        </div>
                    </div>

                </div>

                <hr>

                <div class="row text-center">

                    <div class="col-md-4">
                        <small class="text-muted">Departure</small>
                        <div class="fw-semibold">
                            ${flight.departureTime}
                        </div>
                    </div>

                    <div class="col-md-4">
                        <small class="text-muted">Arrival</small>
                        <div class="fw-semibold">
                            ${flight.arrivalTime}
                        </div>
                    </div>

                    <div class="col-md-4">
                        <small class="text-muted">Price / Ticket</small>
                        <div class="fw-semibold text-success">
                            ₹ ${flight.price}
                        </div>
                    </div>

                </div>

            </div>
        </div>


        <!-- Passenger Details -->
        <div class="card shadow-sm border-0 mb-4">

            <div class="card-body">

                <h5 class="mb-3">Passenger Details</h5>

                <div class="table-responsive">

                    <table class="table table-bordered table-hover align-middle">

                        <thead class="table-dark">
                            <tr>
                                <th>#</th>
                                <th>Name</th>
                                <th>Age</th>
                                <th>Gender</th>
                            </tr>
                        </thead>

                        <tbody>

                            <c:forEach items="${passengers}" var="passenger" varStatus="status">

                                <tr>
                                    <td>${status.index + 1}</td>
                                    <td>${passenger.passengerName}</td>
                                    <td>${passenger.passengerAge}</td>
                                    <td>${passenger.passengerGender}</td>
                                </tr>

                            </c:forEach>

                        </tbody>

                    </table>

                </div>

            </div>

        </div>


        <!-- Total Amount -->
        <div class="card shadow-sm border-0 mb-4">

            <div class="card-body text-end">

                <h4 class="text-primary">
                    Total Amount: ₹ ${flight.price * booking.numberOfPassengers}
                </h4>

            </div>

        </div>


        <!-- Confirm Button -->
        <form action="${pageContext.request.contextPath}/booking/completeBooking"
              method="post">

            <button class="btn btn-success w-100 btn-lg">
                Complete Booking
            </button>

        </form>

    </div>

</div>

<%@ include file="common/footer.jsp" %>