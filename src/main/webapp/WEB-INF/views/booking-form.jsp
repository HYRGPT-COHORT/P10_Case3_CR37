<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="common/header.jsp" %>

<div class="row justify-content-center">

    <div class="col-lg-6">

        <div class="card shadow-lg border-0">

            <div class="card-body p-4">

                <h3 class="text-center text-primary mb-4">
                    Book Flight
                </h3>


                <!-- Flight Details -->

                <div class="card bg-light border-0 mb-4">

                    <div class="card-body">

                        <h5 class="mb-3 text-primary">
                            Flight Details
                        </h5>

                        <div class="row">

                            <div class="col-md-6">

                                <p>
                                    <strong>Flight Number:</strong>
                                    ${flight.flightNumber}
                                </p>

                                <p>
                                    <strong>Route:</strong>
                                    ${flight.source} → ${flight.destination}
                                </p>

                            </div>

                            <div class="col-md-6">

                                <p>
                                    <strong>Departure:</strong>
                                    ${flight.departureTime}
                                </p>

                                <p>
                                    <strong>Arrival:</strong>
                                    ${flight.arrivalTime}
                                </p>

                            </div>

                        </div>

                        <hr>

                        <div class="row text-center">

                            <div class="col-md-6">

                                <small class="text-muted">
                                    Price per seat
                                </small>

                                <div class="fw-semibold text-success">
                                    ₹ ${flight.price}
                                </div>

                            </div>

                            <div class="col-md-6">

                                <small class="text-muted">
                                    Available Seats
                                </small>

                                <div class="fw-semibold">
                                        <span id="availableSeatsDisplay">${availableOnDateMessage}</span>
                                </div>

                            </div>

                        </div>

                    </div>

                </div>


                <c:if test="${not empty errorMessage}">

                    <div class="alert alert-danger text-center">
                        ${errorMessage}
                    </div>

                </c:if>


                <!-- Booking Form -->

                <form:form
                        action="${pageContext.request.contextPath}/booking/book"
                        method="post"
                    id="bookingForm"
                        modelAttribute="booking">

                    <form:hidden path="flightId"/>
                    <form:hidden path="userId"/>


                    <div class="mb-3">

                        <label class="form-label">
                            Journey Date
                        </label>

                        <form:input
                                path="journeyDate"
                                type="date"
                                class="form-control"
                                min="${minDate}"
                                id="journeyDate"/>

                        <form:errors
                                path="journeyDate"
                                cssClass="text-danger small"/>

                        <small class="text-muted d-block mt-1">
                            Availability is checked after you select a date.
                        </small>

                    </div>


                    <div class="mb-3">

                        <label class="form-label">
                            Number of Passengers
                        </label>

                        <form:input
                                path="numberOfPassengers"
                                type="number"
                            class="form-control"
                            min="1"
                            id="numPassengers"
                            />

                        <form:errors
                                path="numberOfPassengers"
                                cssClass="text-danger small"/>

                    </div>


                    <button
                            type="submit"
                            class="btn btn-primary w-100">

                        Continue Booking

                    </button>

                </form:form>


                <div class="text-center mt-4">

                    <a class="btn btn-outline-primary"
                       href="<c:url value='/'/>">

                        Back to Home

                    </a>

                </div>


            </div>

        </div>

    </div>

</div>

<script>
    (function () {
        const today = new Date().toISOString().split("T")[0];
        const journeyDateInput = document.getElementById("journeyDate");
        const bookingForm = document.getElementById("bookingForm");

        if (journeyDateInput) {
            journeyDateInput.setAttribute("min", today);
        }

        if (journeyDateInput && bookingForm) {
            journeyDateInput.addEventListener("change", function () {
                if (!journeyDateInput.value) {
                    return;
                }
                bookingForm.setAttribute("method", "get");
                bookingForm.submit();
            });
        }
    })();
</script>

<%@ include file="common/footer.jsp" %>