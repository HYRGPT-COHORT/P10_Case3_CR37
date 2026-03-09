<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="common/header.jsp" %>

<div class="row justify-content-center">
  <div class="col-lg-10">

    <div class="text-center mb-5">
      <h2 class="fw-bold text-white">Admin Dashboard</h2>

      <p class="text-light">
        Welcome, Admin (<c:out value="${userEmail}" />)
      </p>
    </div>

    <div class="row g-4 justify-content-center">

      <!-- Add Flight Card -->
      <div class="col-md-5">
        <div class="card shadow-lg border-0 h-100 text-center">
          <div class="card-body p-4">

            <h3 class="mb-3">✈</h3>

            <h4 class="card-title text-primary">Add Flight</h4>

            <p class="text-muted">Create and add new flights.</p>

            <a
              class="btn btn-primary mt-3"
              href="<c:url value='/admin/addFlight'/>"
            >
              Add Flight
            </a>

          </div>
        </div>
      </div>

      <!-- View Flights Card -->
      <div class="col-md-5">
        <div class="card shadow-lg border-0 h-100 text-center">
          <div class="card-body p-4">

            <h3 class="mb-3">📋</h3>

            <h4 class="card-title text-success">View Flights</h4>

            <p class="text-muted">
              View all flights and monitor booking status.
            </p>

            <a
              class="btn btn-success mt-3"
              href="<c:url value='/admin/viewFlights'/>"
            >
              View Flights
            </a>

          </div>
        </div>
      </div>

    </div>

    <div class="text-center mt-5">
      <a class="btn btn-primary" href="<c:url value='/logout'/>">
        Logout
      </a>
    </div>

  </div>
</div>

<%@ include file="common/footer.jsp" %>
