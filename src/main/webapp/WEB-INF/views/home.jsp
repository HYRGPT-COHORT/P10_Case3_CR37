<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="common/header.jsp" %>

<div class="row justify-content-center">
  <div class="col-lg-7">

    <!-- Page Title -->
    <div class="text-center mb-4">
      <h2 class="fw-bold text-white">Find Your Flight</h2>
      <p class="text-light">Search and book flights across India easily</p>
    </div>

    <!-- Search Card -->
    <div class="card shadow-lg border-0">
      <div class="card-body p-4">

        <h5 class="mb-4 text-primary">Search Flights</h5>

        <c:if test="${not empty error}">
          <div class="alert alert-danger">
            ${error}
          </div>
        </c:if>

        <form:form
          action="${pageContext.request.contextPath}/searchFlights"
          method="post"
          modelAttribute="flightSearchDTO"
        >

          <div class="row">
            <div class="col-md-6 mb-3">
              <label class="form-label">Source</label>
              <form:input
                path="source"
                class="form-control"
                placeholder="Enter source city"
              />
              <form:errors path="source" cssClass="text-danger small" />
            </div>

            <div class="col-md-6 mb-3">
              <label class="form-label">Destination</label>
              <form:input
                path="destination"
                class="form-control"
                placeholder="Enter destination city"
              />
              <form:errors path="destination" cssClass="text-danger small" />
            </div>
          </div>

          <button type="submit" class="btn btn-primary w-100 mt-2">
            Search Flights
          </button>

        </form:form>

      </div>
    </div>

  </div>
</div>

<%@ include file="common/footer.jsp" %>
