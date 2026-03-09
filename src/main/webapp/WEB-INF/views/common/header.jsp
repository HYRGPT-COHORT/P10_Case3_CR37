<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<title>Flight Reservation System</title>

<!-- Bootstrap -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

<!-- Custom CSS -->
<link rel="stylesheet" href="<c:url value='/resources/css/style.css'/>">

</head>

<body class="d-flex flex-column min-vh-100">

<nav class="navbar navbar-expand-lg navbar-dark bg-dark shadow-sm">

    <div class="container">

        <a class="navbar-brand fw-bold" href="<c:url value='/'/>">
            &#9992; Flight Reservation System
        </a>

        <button class="navbar-toggler"
                type="button"
                data-bs-toggle="collapse"
                data-bs-target="#navbarContent">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="navbarContent">

            <ul class="navbar-nav me-auto">

                <c:choose>

                    <c:when test="${sessionScope.userRole == 'USER'}">

                        <li class="nav-item">
                            <a class="nav-link" href="<c:url value='/user/dashboard'/>">
                                Home
                            </a>
                        </li>

                        <li class="nav-item">
                            <a class="nav-link" href="<c:url value='/user/myBookings'/>">
                                My Bookings
                            </a>
                        </li>

                    </c:when>

                    <c:when test="${sessionScope.userRole == 'ADMIN'}">

                        <li class="nav-item">
                            <a class="nav-link" href="<c:url value='/admin/dashboard'/>">
                                Dashboard
                            </a>
                        </li>

                        <li class="nav-item">
                            <a class="nav-link" href="<c:url value='/admin/addFlight'/>">
                                Add Flight
                            </a>
                        </li>

                        <li class="nav-item">
                            <a class="nav-link" href="<c:url value='/admin/viewFlights'/>">
                                View Bookings
                            </a>
                        </li>

                    </c:when>

                </c:choose>

            </ul>

            <div class="d-flex align-items-center gap-2">

                <c:choose>

                    <c:when test="${not empty sessionScope.userId}">

                        <span class="text-light me-2">
                            Welcome,
                            <c:out value="${sessionScope.userEmail}"/>
                        </span>

                        <a class="btn btn-outline-light btn-sm"
                           href="<c:url value='/logout'/>">
                            Logout
                        </a>

                    </c:when>

                    <c:otherwise>

                        <a class="btn btn-outline-light btn-sm"
                           href="<c:url value='/login'/>">
                            Login
                        </a>

                        <a class="btn btn-warning btn-sm"
                           href="<c:url value='/signup'/>">
                            Sign Up
                        </a>

                    </c:otherwise>

                </c:choose>

            </div>

        </div>

    </div>

</nav>
<!-- Page Container -->
<div class="container mt-4 flex-grow-1">