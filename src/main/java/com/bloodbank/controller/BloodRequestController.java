package com.bloodbank.controller;

import com.bloodbank.model.BloodRequest;
import com.bloodbank.service.BloodRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@Controller
@RequestMapping("/requests")
public class BloodRequestController {

    @Autowired
    private BloodRequestService bloodRequestService;

    @GetMapping
    public String listRequests(Model model) {
        model.addAttribute("requests", bloodRequestService.getAllRequests());
        return "requests/list";
    }

    @GetMapping("/add")
    public String addRequestForm(Model model) {
        model.addAttribute("request", new BloodRequest());
        return "requests/add";
    }

    @PostMapping("/add")
    public String saveRequest(@ModelAttribute BloodRequest request) {
        request.setStatus("PENDING");
        request.setRequestDate(LocalDate.now().toString());
        bloodRequestService.saveRequest(request);
        return "redirect:/requests";
    }

    @GetMapping("/approve/{id}")
    public String approveRequest(@PathVariable Long id) {
        bloodRequestService.updateStatus(id, "APPROVED");
        return "redirect:/requests";
    }

    @GetMapping("/reject/{id}")
    public String rejectRequest(@PathVariable Long id) {
        bloodRequestService.updateStatus(id, "REJECTED");
        return "redirect:/requests";
    }

    @GetMapping("/delete/{id}")
    public String deleteRequest(@PathVariable Long id) {
        bloodRequestService.deleteRequest(id);
        return "redirect:/requests";
    }
}