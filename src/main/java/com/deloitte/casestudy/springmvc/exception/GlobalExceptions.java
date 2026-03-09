package com.deloitte.casestudy.springmvc.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.List;
import java.util.Collections;
import java.util.stream.Collectors;

import com.deloitte.casestudy.springmvc.dto.AddFlightDTO;
import com.deloitte.casestudy.springmvc.dto.SignupDTO;
import com.deloitte.casestudy.springmvc.dto.LoginDTO;
import com.deloitte.casestudy.springmvc.dto.PassengerDTO;
import com.deloitte.casestudy.springmvc.model.Booking;
import com.deloitte.casestudy.springmvc.model.Flight;
import com.deloitte.casestudy.springmvc.service.FlightService;

/**
 * Represents the global exceptions class.
 */
@ControllerAdvice
@Component
public class GlobalExceptions {

	private static final Logger logger = LoggerFactory.getLogger(GlobalExceptions.class);

	@Autowired
	private FlightService flightService;

	/**
	 * Executes create error view operation.
	 * @param viewName the viewName
	 * @param message the message
	 * @param status the status
	 * @return the create error view result
	 */
	private ModelAndView createErrorView(String viewName, String message, HttpStatus status) {
		ModelAndView mv = new ModelAndView(viewName);
		mv.addObject("errorMessage", message);
		mv.setStatus(status);
		return mv;
	}

	/**
	 * Executes is availability request operation.
	 * @param request the request
	 * @return the is availability request result
	 */
	private boolean isAvailabilityRequest(HttpServletRequest request) {
		if (request == null) {
			return false;
		}
		String uri = request.getRequestURI();
		return uri != null && uri.contains("/booking/availability");
	}

	/**
	 * Executes parse local time or null operation.
	 * @param value the value
	 * @return the parse local time or null result
	 */
	private java.time.LocalTime parseLocalTimeOrNull(String value) {
		if (value == null || value.trim().isEmpty()) {
			return null;
		}

		String trimmed = value.trim();
		if (!trimmed.matches("^\\d{2}:\\d{2}(:\\d{2})?$") ) {
			return null;
		}

		return java.time.LocalTime.parse(trimmed);
	}

	/**
	 * Executes parse integer or null operation.
	 * @param value the value
	 * @return the parse integer or null result
	 */
	private Integer parseIntegerOrNull(String value) {
		if (value == null || value.trim().isEmpty()) {
			return null;
		}

		String trimmed = value.trim();
		if (!trimmed.matches("^\\d+$")) {
			return null;
		}

		return Integer.parseInt(trimmed);
	}

	/**
	 * Executes parse big decimal or null operation.
	 * @param value the value
	 * @return the parse big decimal or null result
	 */
	private java.math.BigDecimal parseBigDecimalOrNull(String value) {
		if (value == null || value.trim().isEmpty()) {
			return null;
		}

		String trimmed = value.trim();
		if (!trimmed.matches("^\\d+(\\.\\d+)?$")) {
			return null;
		}

		return new java.math.BigDecimal(trimmed);
	}

	/**
	 * Executes handle user already exists operation.
	 * @param ex the ex
	 * @param request the request
	 * @return the handle user already exists result
	 */
	@ExceptionHandler(UserAlreadyExistsException.class)
	public ModelAndView handleUserAlreadyExists(UserAlreadyExistsException ex, HttpServletRequest request) {
		SignupDTO dto = new SignupDTO();
		dto.setEmail(request.getParameter("email"));

		BeanPropertyBindingResult br = new BeanPropertyBindingResult(dto, "signupDTO");
		br.rejectValue("email", "error.signupDTO", ex.getMessage());

		ModelAndView mv = new ModelAndView("signup");
		mv.addObject("signupDTO", dto);
		mv.addObject("org.springframework.validation.BindingResult.signupDTO", br);
		return mv;
	}

	/**
	 * Executes handle flight id already exists operation.
	 * @param ex the ex
	 * @param request the request
	 * @return the handle flight id already exists result
	 */
	@ExceptionHandler(FlightIdAlreadyExistsException.class)
	public ModelAndView handleFlightIdAlreadyExists(FlightIdAlreadyExistsException ex, HttpServletRequest request) {
		AddFlightDTO dto = new AddFlightDTO();
		dto.setFlightNumber(request.getParameter("flightNumber"));
		dto.setSource(request.getParameter("source"));
		dto.setDestination(request.getParameter("destination"));
		dto.setDepartureTime(parseLocalTimeOrNull(request.getParameter("departureTime")));
		dto.setArrivalTime(parseLocalTimeOrNull(request.getParameter("arrivalTime")));
		dto.setTotalSeats(parseIntegerOrNull(request.getParameter("totalSeats")));
		dto.setPrice(parseBigDecimalOrNull(request.getParameter("price")));

		BeanPropertyBindingResult br = new BeanPropertyBindingResult(dto, "addFlightDTO");
		br.rejectValue("flightNumber", "error.addFlightDTO", ex.getMessage());

		ModelAndView mv = new ModelAndView("add-flight");
		mv.addObject("addFlightDTO", dto);
		mv.addObject("org.springframework.validation.BindingResult.addFlightDTO", br);
		return mv;
	}

	/**
	 * Executes handle user not found operation.
	 * @param ex the ex
	 * @param request the request
	 * @return the handle user not found result
	 */
	@ExceptionHandler(UserNotFoundException.class)
	public ModelAndView handleUserNotFound(UserNotFoundException ex, HttpServletRequest request) {
		LoginDTO dto = new LoginDTO();
		dto.setEmail(request.getParameter("email"));

		ModelAndView mv = new ModelAndView("login");
		mv.addObject("loginDTO", dto);
		mv.addObject("errorMessage", ex.getMessage());
		return mv;
	}

	/**
	 * Executes handle flight not found operation.
	 * @param ex the ex
	 * @param request the request
	 * @return the handle flight not found result
	 */
	@ExceptionHandler(FlightNotFoundException.class)
	public Object handleFlightNotFound(FlightNotFoundException ex, HttpServletRequest request) {
		if (isAvailabilityRequest(request)) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body("ERR|" + ex.getMessage());
		}

		// Redirect to home with error query param so existing home.jsp shows it
		ModelAndView mv = new ModelAndView("redirect:/");
		mv.addObject("error", ex.getMessage());
		return mv;
	}

	/**
	 * Executes handle invalid booking operation.
	 * @param ex the ex
	 * @param session the session
	 * @return the handle invalid booking result
	 */
	@ExceptionHandler(InvalidBookingException.class)
	public ModelAndView handleInvalidBooking(InvalidBookingException ex, HttpSession session) {
		Booking bookingData = (Booking) session.getAttribute("bookingData");
		Object passengersObj = session.getAttribute("passengers");
		List<PassengerDTO> passengers = null;

		if (passengersObj == null) {
			passengers = null;
		} else if (passengersObj instanceof List<?>) {
			passengers = ((List<?>) passengersObj).stream()
					.filter(PassengerDTO.class::isInstance)
					.map(PassengerDTO.class::cast)
					.collect(Collectors.toList());
		} else {
			passengers = Collections.emptyList();
		}

		if (bookingData == null || passengers == null) {
			ModelAndView mv = new ModelAndView("redirect:/");
			mv.addObject("error", ex.getMessage());
			return mv;
		}

		ModelAndView mv = new ModelAndView("booking-confirmation");
		mv.addObject("errorMessage", ex.getMessage());
		mv.addObject("booking", bookingData);
		mv.addObject("passengers", passengers);

		try {
			Flight flight = flightService.findById(bookingData.getFlightId());
			mv.addObject("flight", flight);
		} catch (FlightNotFoundException fnf) {
			ModelAndView redirect = new ModelAndView("redirect:/");
			redirect.addObject("error", fnf.getMessage());
			return redirect;
		}

		return mv;
	}

	/**
	 * Executes handle ticket or booking not found operation.
	 * @param ex the ex
	 * @return the handle ticket or booking not found result
	 */
	@ExceptionHandler({TicketNotFoundException.class, BookingNotFoundException.class})
	public ModelAndView handleTicketOrBookingNotFound(RuntimeException ex) {
		ModelAndView mv = new ModelAndView("redirect:/user/dashboard");
		mv.addObject("error", ex.getMessage());
		return mv;
	}

	// Keep a generic fallback for truly unexpected exceptions. Custom, expected
	// exceptions are handled in controllers so messages appear on the relevant pages.
	/**
	 * Executes handle bad request exceptions operation.
	 * @param ex the ex
	 * @param request the request
	 * @return the handle bad request exceptions result
	 */
	@ExceptionHandler({IllegalArgumentException.class, NumberFormatException.class, java.time.format.DateTimeParseException.class})
	@ResponseBody
	public Object handleBadRequestExceptions(Exception ex, HttpServletRequest request) {
		if (isAvailabilityRequest(request)) {
			String msg = ex.getMessage() != null ? ex.getMessage() : "Invalid request";
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("ERR|" + msg);
		}

		return createErrorView("error", "Invalid request.", HttpStatus.BAD_REQUEST);
	}

	/**
	 * Executes handle all operation.
	 * @param ex the ex
	 * @param request the request
	 * @return the handle all result
	 */
	@ExceptionHandler(Exception.class)
	public Object handleAll(Exception ex, HttpServletRequest request) {
		logger.error("Unhandled exception: ", ex);

		if (isAvailabilityRequest(request)) {
			String msg = ex.getMessage() != null ? ex.getMessage() : "An unexpected error occurred";
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("ERR|" + msg);
		}

		return createErrorView("error", "An unexpected error occurred. Please try again later.", HttpStatus.INTERNAL_SERVER_ERROR);
	}

}
