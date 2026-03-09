package com.deloitte.casestudy.springmvc.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.deloitte.casestudy.springmvc.model.Flight;
import com.deloitte.casestudy.springmvc.service.FlightService;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;
import java.util.List;

import com.deloitte.casestudy.springmvc.dto.FlightSearchDTO;

/**
 * Represents the home controller class.
 */
@Controller
public class HomeController {

    private static final Logger logger = LoggerFactory.getLogger(HomeController.class);

    @Autowired
    private FlightService flightService;

    /**
     * Executes home operation.
     * @param model the model
     * @param session the session
     * @return the home result
     */
    @GetMapping("/")
    public String home(Model model, HttpSession session) {

        String role= (String) session.getAttribute("userRole");
        if("ADMIN".equals(role)) {
            return "redirect:/admin/dashboard";
        }

        logger.info("Home page accessed");

        model.addAttribute("flightSearchDTO", new FlightSearchDTO());

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId != null) {
            model.addAttribute("loggedIn", true);
            model.addAttribute("userRole", session.getAttribute("userRole"));
        }

        return "home";
    }

    /**
     * Executes search flights operation.
     * @param searchDTO the searchDTO
     * @param result the result
     * @param model the model
     * @param session the session
     * @return the search flights result
     */
    @PostMapping("/searchFlights")
    public String searchFlights(@Valid @ModelAttribute("flightSearchDTO") FlightSearchDTO searchDTO,
                                BindingResult result,
                                Model model,
                                HttpSession session) {

        if (result.hasErrors()) {
            return "home";
        }

        String source = searchDTO.getSource().trim();
        String destination = searchDTO.getDestination().trim();

        logger.info("Searching flights from {} to {}", source, destination);

        List<Flight> flights = flightService.searchFlights(source, destination);

        if (flights.isEmpty()) {
            model.addAttribute("message", "No flights found for the selected route");
        }

        model.addAttribute("flights", flights);
        model.addAttribute("source", source);
        model.addAttribute("destination", destination);

        return "search-results";
    }
    
    /**
     * Executes logout operation.
     * @param session the session
     * @return the logout result
     */
    @GetMapping("/logout")
    public String logout(HttpSession session) {

        logger.info("User logged out");
        session.invalidate();

        return "redirect:/";
    }
}