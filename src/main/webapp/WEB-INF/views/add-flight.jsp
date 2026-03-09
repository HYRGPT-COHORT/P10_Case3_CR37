<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="common/header.jsp" %>

<div class="row justify-content-center">

    <div class="col-lg-6">

        <div class="card shadow-lg border-0">

            <div class="card-body p-4">

                <h3 class="text-center text-primary mb-4">
                    Add New Flight
                </h3>

                <div class="alert alert-warning small">
                    All flights run daily.
                </div>

                <!-- Success Message -->
                <c:if test="${not empty successMessage}">
                    <div class="alert alert-success text-center">
                        ${successMessage}
                    </div>
                </c:if>

                <!-- Error Message -->
                <c:if test="${not empty errorMessage}">
                    <div class="alert alert-danger text-center">
                        ${errorMessage}
                    </div>
                </c:if>


                <form:form method="post"
                           action="${pageContext.request.contextPath}/admin/addFlight"
                           modelAttribute="addFlightDTO">

                    <!-- Flight Number -->
                    <div class="mb-3">

                        <label class="form-label">Flight Number</label>

                        <form:input path="flightNumber"
                                    cssClass="form-control"
                                    placeholder="e.g. AI101"/>

                        <form:errors path="flightNumber"
                                     cssClass="text-danger small"/>

                    </div>


                    <!-- Source & Destination -->

                    <div class="row">

                        <div class="col-md-6 mb-3">

                            <label class="form-label">Source</label>

                            <form:input path="source"
                                        cssClass="form-control"
                                        placeholder="Departure city"/>

                            <form:errors path="source"
                                         cssClass="text-danger small"/>

                        </div>


                        <div class="col-md-6 mb-3">

                            <label class="form-label">Destination</label>

                            <form:input path="destination"
                                        cssClass="form-control"
                                        placeholder="Arrival city"/>

                            <form:errors path="destination"
                                         cssClass="text-danger small"/>

                        </div>

                    </div>


                    <!-- Time -->

                    <div class="row">

                        <div class="col-md-6 mb-3">

                            <label class="form-label">Departure Time</label>

                            <form:input path="departureTime"
                                        type="time"
                                        cssClass="form-control"/>

                            <form:errors path="departureTime"
                                         cssClass="text-danger small"/>

                        </div>


                        <div class="col-md-6 mb-3">

                            <label class="form-label">Arrival Time</label>

                            <form:input path="arrivalTime"
                                        type="time"
                                        cssClass="form-control"/>

                            <form:errors path="arrivalTime"
                                         cssClass="text-danger small"/>

                        </div>

                    </div>


                    <!-- Seats & Price -->

                    <div class="row">

                        <div class="col-md-6 mb-3">

                            <label class="form-label">Total Seats</label>

                            <form:input path="totalSeats"
                                        type="number"
                                        cssClass="form-control"
                                        placeholder="Minimum 20 seats"/>

                            <form:errors path="totalSeats"
                                         cssClass="text-danger small"/>

                        </div>


                        <div class="col-md-6 mb-3">

                            <label class="form-label">Price (₹)</label>

                            <form:input path="price"
                                        type="number"
                                        cssClass="form-control"
                                        step="0.01"
                                        placeholder="Enter ticket price"/>

                            <form:errors path="price"
                                         cssClass="text-danger small"/>

                        </div>

                    </div>


                    <!-- Submit Button -->

                    <button type="submit"
                            class="btn btn-primary w-100 mt-2">

                        Add Flight

                    </button>

                </form:form>


                <!-- Back Button -->

                <div class="text-center mt-4">

                    <a class="btn btn-outline-primary"
                       href="<c:url value='/admin/dashboard'/>">

                        Back to Dashboard

                    </a>

                </div>

            </div>

        </div>

    </div>

</div>

<%@ include file="common/footer.jsp" %>