package com.deloitte.casestudy.springmvc.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.deloitte.casestudy.springmvc.dto.LoginDTO;
import com.deloitte.casestudy.springmvc.dto.SignupDTO;
import com.deloitte.casestudy.springmvc.model.User;
import com.deloitte.casestudy.springmvc.service.UserService;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

/**
 * Represents the user controller class.
 */
@Controller
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    // ================= SIGNUP =================

    /**
     * Executes show signup form operation.
     * @param model the model
     * @return the show signup form result
     */
    @GetMapping("/signup")
    public String showSignupForm(Model model) {

        logger.info("Signup page accessed");

        model.addAttribute("signupDTO", new SignupDTO());

        return "signup";
    }

    /**
     * Executes signup operation.
     * @param signupDTO the signupDTO
     * @param result the result
     * @param redirectAttributes the redirectAttributes
     * @param model the model
     * @return the signup result
     */
    @PostMapping("/signup")
    public String signup(@Valid @ModelAttribute("signupDTO") SignupDTO signupDTO,
                         BindingResult result,
                         RedirectAttributes redirectAttributes,
                         Model model) {

        logger.info("Processing signup for email: {}", signupDTO.getEmail());

        if (result.hasErrors()) {
            logger.warn("Signup validation failed");
            return "signup";
        }

        userService.register(signupDTO);

        logger.info("User registered successfully: {}", signupDTO.getEmail());


        // After successful registration, redirect to login page with success message
        redirectAttributes.addFlashAttribute("successMessage", "Registration successful! Please login.");

        return "redirect:/login";
    }


    // ================= LOGIN =================

    /**
     * Executes show login form operation.
     * @param model the model
     * @return the show login form result
     */
    @GetMapping("/login")
    public String showLoginForm(Model model) {

        logger.info("Login page accessed");

        model.addAttribute("loginDTO", new LoginDTO());

        return "login";
    }

    /**
     * Executes login operation.
     * @param loginDTO the loginDTO
     * @param result the result
     * @param session the session
     * @param model the model
     * @return the login result
     */
    @PostMapping("/login")
    public String login(@Valid @ModelAttribute("loginDTO") LoginDTO loginDTO,
                        BindingResult result,
                        HttpSession session,
                        Model model) {

        logger.info("Processing login for email: {}", loginDTO.getEmail());

        if (result.hasErrors()) {

            logger.warn("Login validation failed");

            return "login";
        }

        User loggedInUser = userService.login(loginDTO.getEmail(), loginDTO.getPassword());

        session.setAttribute("userId", loggedInUser.getUserId());
        session.setAttribute("userEmail", loggedInUser.getEmail());
        session.setAttribute("userRole", loggedInUser.getRole());

        logger.info("User {} logged in successfully with role {}",
                loggedInUser.getEmail(),
                loggedInUser.getRole());

        String redirectURL = (String) session.getAttribute("redirectAfterLogin");

        if (redirectURL != null) {

            session.removeAttribute("redirectAfterLogin");

            return "redirect:" + redirectURL;
        }

        if ("ADMIN".equalsIgnoreCase(loggedInUser.getRole())) {
            return "redirect:/admin/dashboard";
        } else {
            return "redirect:/user/dashboard";
        }
    }
}