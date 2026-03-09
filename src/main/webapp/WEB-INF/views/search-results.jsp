<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="common/header.jsp" %>

<div class="row justify-content-center">
  <div class="col-lg-10">

    <!-- Page Title -->
    <div class="text-center mb-4">
      <h2 class="fw-bold text-white">Available Flights</h2>

      <p class="text-light">
        ${source} → ${destination}
      </p>
    </div>

    <c:if test="${not empty message}">
      <div class="alert alert-info text-center">
        ${message}
      </div>
    </c:if>

    <c:if test="${not empty flights}">
      <div class="card shadow-lg border-0">
        <div class="card-body">
          <div class="table-responsive">
            <table class="table table-hover align-middle">
              <thead class="table-dark">
                <tr>
                  <th>Flight</th>
                  <th>Route</th>
                  <th>Departure</th>
                  <th>Arrival</th>
                  <th>Seats (per day)</th>
                  <th>Price</th>
                  <th>Action</th>
                </tr>
              </thead>

              <tbody>
                <c:forEach items="${flights}" var="flight">
                  <tr>
                    <td class="fw-semibold">
                      ${flight.flightNumber}
                    </td>

                    <td>
                      ${flight.source} → ${flight.destination}
                    </td>

                    <td>
                      ${flight.departureTime}
                    </td>

                    <td>
                      ${flight.arrivalTime}
                    </td>

                    <td>
                      <span class="badge bg-info text-dark">
                        ${flight.totalSeats} seats
                      </span>
                      <div class="small text-muted">
                        Availability varies by date
                      </div>
                    </td>

                    <td class="fw-semibold text-success">
                      ₹ ${flight.price}
                    </td>

                    <td>
                      <a
                        class="btn btn-primary btn-sm"
                        href="<c:url value='/booking/book?flightId=${flight.flightId}'/>"
                      >
                        Book
                      </a>
                    </td>
                  </tr>
                </c:forEach>
              </tbody>
            </table>
          </div>
        </div>
      </div>
    </c:if>

    <div class="text-center mt-4">
      <a class="btn btn-primary" href="<c:url value='/'/>">
        Back to Search
      </a>
    </div>

  </div>
</div>

<%@ include file="common/footer.jsp" %>
