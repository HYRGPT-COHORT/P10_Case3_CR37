<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="common/header.jsp" %>

<div class="row justify-content-center">
  <div class="col-md-5">
    <div class="card shadow-lg border-0">
      <div class="card-body p-4">

        <h3 class="text-center mb-4 text-primary">Login</h3>

        <c:if test="${not empty successMessage}">
          <div class="alert alert-success text-center">
            ${successMessage}
          </div>
        </c:if>

        <c:if test="${not empty errorMessage}">
          <div class="alert alert-danger text-center">
            ${errorMessage}
          </div>
        </c:if>

        <form:form method="post" modelAttribute="loginDTO">

          <div class="mb-3">
            <label class="form-label">Email</label>
            <form:input
              path="email"
              type="email"
              class="form-control"
              placeholder="Enter your email"
            />
            <form:errors path="email" cssClass="text-danger small" />
          </div>

          <div class="mb-3">
            <label class="form-label">Password</label>
            <form:password
              path="password"
              class="form-control"
              placeholder="Enter your password"
            />
            <form:errors path="password" cssClass="text-danger small" />
          </div>

          <button type="submit" class="btn btn-primary w-100 mt-2">
            Login
          </button>

        </form:form>

        <div class="text-center mt-3">
          <p class="mb-1">
            Don't have an account?
            <a href="<c:url value='/signup'/>">Sign Up</a>
          </p>

          <a href="<c:url value='/'/>">
            Back to Home
          </a>
        </div>

      </div>
    </div>
  </div>
</div>

<%@ include file="common/footer.jsp" %>
