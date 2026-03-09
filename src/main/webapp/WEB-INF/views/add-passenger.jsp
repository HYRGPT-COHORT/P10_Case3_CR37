<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="common/header.jsp" %>

<div class="row justify-content-center">

    <div class="col-md-6">

        <h2 class="text-center mb-4">
            Passenger Details
        </h2>

        <!-- Progress indicator -->
        <div class="text-center mb-3">
            <span class="badge bg-primary fs-6">
                Passenger ${passengerNumber} of ${totalPassengers}
            </span>
        </div>

        <div class="card shadow-sm border-0">

            <div class="card-body p-4">

                <form:form action="${pageContext.request.contextPath}/booking/addPassenger"
                           method="post"
                           modelAttribute="passenger"
                           novalidate="true">

                    


                    <!-- Passenger Name -->
                    <div class="mb-3">

                        <label class="form-label">
                            Passenger Name
                        </label>

                        <form:input path="passengerName"
                                    cssClass="form-control"
                                    placeholder="Enter full name"
                                    maxlength="50"/>

                        <form:errors path="passengerName"
                                     cssClass="text-danger small"/>

                    </div>


                    <!-- Passenger Age -->
                    <div class="mb-3">

                        <label class="form-label">
                            Passenger Age
                        </label>

                        <form:input path="passengerAge"
                                    type="number"
                                    cssClass="form-control"
                                    min="1"
                                    max="120"/>

                        <form:errors path="passengerAge"
                                     cssClass="text-danger small"/>

                    </div>


                    <!-- Gender -->
                    <div class="mb-3">

                        <label class="form-label">
                            Gender
                        </label>

                        <form:select path="passengerGender"
                                     cssClass="form-select">

                            <form:option value="" label="Select Gender"/>
                            <form:option value="Male" label="Male"/>
                            <form:option value="Female" label="Female"/>
                            <form:option value="Other" label="Other"/>

                        </form:select>

                        <form:errors path="passengerGender"
                                     cssClass="text-danger small"/>

                    </div>


                    <!-- Hidden fields -->
                    <input type="hidden"
                           name="passengerNumber"
                           value="${passengerNumber}" />

                    <input type="hidden"
                           name="totalPassengers"
                           value="${totalPassengers}" />


                    <!-- Submit Button -->
                    <button type="submit"
                            class="btn btn-primary w-100">

                        <c:choose>

                            <c:when test="${passengerNumber < totalPassengers}">
                                Next Passenger
                            </c:when>

                            <c:otherwise>
                                Review Booking
                            </c:otherwise>

                        </c:choose>

                    </button>

                </form:form>

            </div>

        </div>

    </div>

</div>

<%@ include file="common/footer.jsp" %>