package com.deloitte.casestudy.springmvc.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.when;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.mvc.support.RedirectAttributesModelMap;

import com.deloitte.casestudy.springmvc.controller.UserController;
import com.deloitte.casestudy.springmvc.dto.LoginDTO;
import com.deloitte.casestudy.springmvc.dto.SignupDTO;
import com.deloitte.casestudy.springmvc.model.User;
import com.deloitte.casestudy.springmvc.service.UserService;

@RunWith(MockitoJUnitRunner.class)
public class AuthUnitTest {

	@Mock
	private UserService userService;

	@InjectMocks
	private UserController userController;

	@Before
	public void setup() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	public void signup_success_redirectsToLogin_and_setsFlashMessage() {
		SignupDTO dto = new SignupDTO();
		dto.setEmail("test@example.com");
		dto.setPassword("password");
		dto.setRole("USER");

		BindingResult result = org.mockito.Mockito.mock(BindingResult.class);
		when(result.hasErrors()).thenReturn(false);

		RedirectAttributesModelMap redirectAttributes = new RedirectAttributesModelMap();
		Model model = new ExtendedModelMap();

		when(userService.register(dto)).thenReturn(new User(1, dto.getEmail(), dto.getPassword(), dto.getRole(), "now"));

		String view = userController.signup(dto, result, redirectAttributes, model);

		assertEquals("redirect:/login", view);
		assertTrue(redirectAttributes.getFlashAttributes().containsKey("successMessage"));
	}

	@Test
	public void signup_validationError_returnsSignupView() {
		SignupDTO dto = new SignupDTO();
		dto.setEmail("");

		BindingResult result = org.mockito.Mockito.mock(BindingResult.class);
		when(result.hasErrors()).thenReturn(true);

		RedirectAttributesModelMap redirectAttributes = new RedirectAttributesModelMap();
		Model model = new ExtendedModelMap();

		String view = userController.signup(dto, result, redirectAttributes, model);

		assertEquals("signup", view);
	}

	@Test
	public void login_success_adminRedirectsToAdminDashboard_and_sessionPopulated() {
		LoginDTO dto = new LoginDTO();
		dto.setEmail("admin@example.com");
		dto.setPassword("adminpass");

		BindingResult result = org.mockito.Mockito.mock(BindingResult.class);
		when(result.hasErrors()).thenReturn(false);

		User admin = new User(2, dto.getEmail(), dto.getPassword(), "ADMIN", "now");
		when(userService.login(dto.getEmail(), dto.getPassword())).thenReturn(admin);

		MockHttpSession session = new MockHttpSession();
		Model model = new ExtendedModelMap();

		String view = userController.login(dto, result, session, model);

		assertEquals("redirect:/admin/dashboard", view);
		assertEquals(admin.getUserId(), session.getAttribute("userId"));
		assertEquals(admin.getEmail(), session.getAttribute("userEmail"));
		assertEquals(admin.getRole(), session.getAttribute("userRole"));
	}

	@Test
	public void login_validationError_returnsLoginView() {
		LoginDTO dto = new LoginDTO();
		dto.setEmail("");

		BindingResult result = org.mockito.Mockito.mock(BindingResult.class);
		when(result.hasErrors()).thenReturn(true);

		MockHttpSession session = new MockHttpSession();
		Model model = new ExtendedModelMap();

		String view = userController.login(dto, result, session, model);

		assertEquals("login", view);
	}
}
