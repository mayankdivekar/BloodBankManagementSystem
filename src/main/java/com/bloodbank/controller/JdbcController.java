package com.bloodbank.controller;

import com.bloodbank.repository.BloodBankJdbcDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/jdbc")
public class JdbcController {

    @Autowired
    private BloodBankJdbcDao jdbcDao;

    // Show JDBC search page
    @GetMapping("/search")
    public String searchPage() {
        return "jdbc/search";
    }

    // Search donors by blood group using PreparedStatement
    @GetMapping("/search/donors")
    public String searchDonors(@RequestParam String bloodGroup, Model model) {
        model.addAttribute("donors", 
            jdbcDao.getDonorsByBloodGroupJdbc(bloodGroup));
        model.addAttribute("bloodGroup", bloodGroup);
        return "jdbc/search";
    }

    // Show urgent request form
    @GetMapping("/urgent")
    public String urgentForm() {
        return "jdbc/urgent";
    }

    // Submit urgent request using PreparedStatement
    @PostMapping("/urgent")
    public String submitUrgent(
            @RequestParam String hospitalName,
            @RequestParam String bloodGroup,
            @RequestParam int units,
            @RequestParam String patientName,
            @RequestParam String contact,
            Model model) {
        jdbcDao.insertUrgentRequest(hospitalName, bloodGroup, 
                                    units, patientName, contact);
        model.addAttribute("success", 
            "Urgent request submitted successfully!");
        return "jdbc/urgent";
    }
}