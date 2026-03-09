<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="common/header.jsp" %>

<div class="row justify-content-center">
  <div class="col-md-5">
    <div class="card shadow-lg border-0">
      <div class="card-body p-4">

        <h3 class="text-center mb-4 text-primary">Create Account</h3>

        <c:if test="${not empty errorMessage}">
          <div class="alert alert-danger text-center">
            ${errorMessage}
          </div>
        </c:if>

        <form:form method="post" modelAttribute="signupDTO">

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
              placeholder="Enter password"
            />
            <form:errors path="password" cssClass="text-danger small" />
          </div>

          <div class="mb-3">
            <label class="form-label">Role</label>
            <form:select path="role" class="form-select">
              <form:option value="" label="Select Role" />
              <form:option value="USER" label="User" />
              <form:option value="ADMIN" label="Admin" />
            </form:select>
            <form:errors path="role" cssClass="text-danger small" />
          </div>

          <button type="submit" class="btn btn-primary w-100 mt-2">
            Sign Up
          </button>

        </form:form>

        <div class="text-center mt-3">
          <p class="mb-1">
            Already have an account?
            <a href="<c:url value='/login'/>">Login</a>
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
