package com.bloodbank.controller;

import com.bloodbank.model.Donor;
import com.bloodbank.service.DonorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/donors")
public class DonorController {

    @Autowired
    private DonorService donorService;

    @GetMapping
    public String listDonors(Model model) {
        model.addAttribute("donors", donorService.getAllDonors());
        return "donors/list";
    }

    @GetMapping("/add")
    public String addDonorForm(Model model) {
        model.addAttribute("donor", new Donor());
        return "donors/add";
    }

    @PostMapping("/add")
    public String saveDonor(@ModelAttribute Donor donor) {
        donor.setStatus("ACTIVE");
        donorService.saveDonor(donor);
        return "redirect:/donors";
    }

    @GetMapping("/edit/{id}")
    public String editDonorForm(@PathVariable Long id, Model model) {
        model.addAttribute("donor", donorService.getDonorById(id));
        return "donors/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateDonor(@PathVariable Long id, @ModelAttribute Donor donor) {
        donor.setId(id);
        donorService.updateDonor(donor);
        return "redirect:/donors";
    }

    @GetMapping("/delete/{id}")
    public String deleteDonor(@PathVariable Long id) {
        donorService.deleteDonor(id);
        return "redirect:/donors";
    }
}