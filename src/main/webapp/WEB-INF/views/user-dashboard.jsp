<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="common/header.jsp" %>

<div class="row justify-content-center">

    <div class="col-lg-10">

        <div class="text-center mb-5">

            <h2 class="fw-bold text-white">
                User Dashboard
            </h2>

            <p class="text-light">
                Welcome, <strong>${userEmail}</strong>
            </p>

        </div>


        <div class="row g-4 justify-content-center">

            <!-- Search Flights -->
            <div class="col-md-5">

                <div class="card shadow-lg border-0 text-center h-100">

                    <div class="card-body p-4">

                        <h3 class="mb-3">✈</h3>

                        <h4 class="card-title text-primary">
                            Search Flights
                        </h4>

                        <p class="text-muted">
                            Find and book flights across different cities.
                        </p>

                        <a class="btn btn-primary mt-3"
                           href="<c:url value='/'/>">

                            Search Flights

                        </a>

                    </div>

                </div>

            </div>


            <!-- My Bookings -->
            <div class="col-md-5">

                <div class="card shadow-lg border-0 text-center h-100">

                    <div class="card-body p-4">

                        <h3 class="mb-3">📖</h3>

                        <h4 class="card-title text-success">
                            My Bookings
                        </h4>

                        <p class="text-muted">
                            View and manage your booked tickets.
                        </p>

                        <a class="btn btn-success mt-3"
                           href="<c:url value='/user/myBookings'/>">

                            View Bookings

                        </a>

                    </div>

                </div>

            </div>

        </div>


        <div class="text-center mt-5">

            <a class="btn btn-primary"
               href="<c:url value='/logout'/>">

                Logout

            </a>

        </div>

    </div>

</div>

<%@ include file="common/footer.jsp" %>