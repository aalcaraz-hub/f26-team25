package com.example.salonSearcher.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.validation.BindingResult;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.salonSearcher.dto.BookRequest;
import com.example.salonSearcher.dto.CustomerRegistrationRequest;
import com.example.salonSearcher.dto.CustomerResponse;
import com.example.salonSearcher.dto.CustomerUpdateRequest;
import com.example.salonSearcher.service.CustomerService;
import com.example.salonSearcher.dto.ReviewRequest;
import com.example.salonSearcher.service.ReviewService;
import com.example.salonSearcher.service.AppointmentService;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.example.salonSearcher.repository.BeautyServiceRepository;
import com.example.salonSearcher.repository.TimeslotRepository;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequestMapping
public class CustomerUIController {

    private final CustomerService customerService;
    private final ReviewService reviewService;
    private final AppointmentService appointmentService;
    private final BeautyServiceRepository beautyServiceRepository;
    private final TimeslotRepository timeslotRepository;

    public CustomerUIController(CustomerService customerService, ReviewService reviewService, AppointmentService appointmentService, BeautyServiceRepository beautyServiceRepository, TimeslotRepository timeslotRepository) {
        this.customerService = customerService;
        this.reviewService = reviewService;
        this.appointmentService = appointmentService;
        this.beautyServiceRepository = beautyServiceRepository;
        this.timeslotRepository = timeslotRepository;
    }

    @GetMapping("/customers")
    public String showRegistrationForm(Model model){
        model.addAttribute("customer", new CustomerRegistrationRequest("", "", "", ""));
        return "login";  
    }

    @PostMapping("/customers")
    public String registerCustomer(@Valid @ModelAttribute("customer") CustomerRegistrationRequest request, BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes, HttpSession session){
        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Please correct the errors in the form.");

            return "redirect:/customers";
        }
        try {
            CustomerResponse customer = customerService.register(request);
            session.setAttribute("customerId", customer.id());
            session.setAttribute("customer", customer);
            
            redirectAttributes.addFlashAttribute("successMessage", "Your account has been created successfully!");
            redirectAttributes.addFlashAttribute("customerId", customer.id());
            redirectAttributes.addFlashAttribute("customer", customer);

            return "redirect:/profile";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/customers";
        }
    }

    @GetMapping("/profile")
    public String showProfile(Model model, HttpSession session){
        Long customerId = (Long) session.getAttribute("customerId");
        if (customerId == null) {
            return "redirect:/customers";
        }
        model.addAttribute("customer", session.getAttribute("customer"));
        model.addAttribute("appointments", appointmentService.listForCustomer(customerId));
        return "profile";
    }

    @PostMapping("/profile")
    public String updateProfile(@RequestParam Long customerId, @Valid @ModelAttribute CustomerUpdateRequest request, BindingResult bindingResult, RedirectAttributes redirectAttributes, HttpSession session){
        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Please correct the errors in the form.");
            return "redirect:/profile";
        }
        try {
            CustomerResponse updatedCustomer = customerService.updateProfile(customerId, request);
            redirectAttributes.addFlashAttribute("successMessage", "Your profile has been updated successfully!");
            redirectAttributes.addFlashAttribute("customer", updatedCustomer);
            session.setAttribute("customer", updatedCustomer);
            return "redirect:/profile";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/profile";
        }
    }

    @GetMapping("/")
    public String showHome(){
        return "index";
    }

    @GetMapping("/browse")
    public String showBrowse(){
        return "browse";
    }
    
    @GetMapping("/provider-hair")
    public String showProviderHair(){
        return "provider-hair";
    }

    @GetMapping("/provider-nails")
    public String showProviderNails(){
        return "provider-nails";
    }

    @GetMapping("/provider-skin")
    public String showProviderSkin(){
        return "provider-skin";
    }

    @GetMapping("/booking")
    public String showBookingPage(HttpSession session, Model model) {
        Long customerId = (Long) session.getAttribute("customerId");
        if (customerId == null) {
            return "redirect:/customers";
        }
        Long providerId = 1L;
        model.addAttribute("beautyServices", beautyServiceRepository.findAllByProviderId(providerId));
        model.addAttribute("timeslots", timeslotRepository.findAllByProviderIdAndIsAvailableTrueOrderByStartTime(providerId));
        return "booking";
    }

    @PostMapping("/booking")
    public String bookAppointment(
        @RequestParam Long beautyServiceId,
        @RequestParam Long timeslotId,
        @RequestParam(required = false, defaultValue = "") String notes,
        @RequestParam(required = false, defaultValue = "") String level,
        @RequestParam(required = false, defaultValue = "") String location,
        HttpSession session,
        RedirectAttributes redirectAttributes
    ) {
        Long customerId = (Long) session.getAttribute("customerId");
        if (customerId == null) {
            return "redirect:/customers";
        }
        try {
            BookRequest request = new BookRequest(beautyServiceId, timeslotId, notes, level, location);
            appointmentService.book(customerId, request);
            redirectAttributes.addFlashAttribute("successMessage", "Your appointment has been booked successfully!");
            return "redirect:/profile";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/booking";
        }
    }
    
    @PostMapping("/appointments/{id}/cancel")
    public String cancelAppointment(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            appointmentService.cancel(id);
            redirectAttributes.addFlashAttribute("successMessage", "Your appointment has been cancelled successfully!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/profile";
    }

   @GetMapping("/appointments/{id}/review")
    public String showReviewForm(@PathVariable Long id, Model model, HttpSession session) {
        Long customerId = (Long) session.getAttribute("customerId");
        if (customerId == null) {
            return "redirect:/customers";
        }
        model.addAttribute("appointmentId", id);
        model.addAttribute("reviewRequest", new ReviewRequest(0, ""));
        return "review";
    }

    @PostMapping("/appointments/{id}/review")
    public String submitReview(@PathVariable Long id, @RequestParam Long customerId, @RequestParam Integer rating, @RequestParam(required = false) String comments, RedirectAttributes redirectAttributes){
        ReviewRequest request = new ReviewRequest(rating, comments);
        try {
            reviewService.create(customerId, id, request);
            redirectAttributes.addFlashAttribute("successMessage", "Your review has been submitted successfully!");
            return "redirect:/profile";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/profile";
        }
    }
}