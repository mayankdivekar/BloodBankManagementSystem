package com.bloodbank.controller;

import com.bloodbank.model.Appointment;
import com.bloodbank.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @GetMapping
    public String listAppointments(Model model) {
        model.addAttribute("appointments", appointmentService.getAllAppointments());
        return "appointments/list";
    }

    @GetMapping("/add")
    public String addAppointmentForm(Model model) {
        model.addAttribute("appointment", new Appointment());
        return "appointments/add";
    }

    @PostMapping("/add")
    public String saveAppointment(@ModelAttribute Appointment appointment) {
        appointment.setStatus("PENDING");
        appointmentService.saveAppointment(appointment);
        return "redirect:/appointments";
    }

    @GetMapping("/confirm/{id}")
    public String confirmAppointment(@PathVariable Long id) {
        appointmentService.updateStatus(id, "CONFIRMED");
        return "redirect:/appointments";
    }

    @GetMapping("/cancel/{id}")
    public String cancelAppointment(@PathVariable Long id) {
        appointmentService.updateStatus(id, "CANCELLED");
        return "redirect:/appointments";
    }

    @GetMapping("/delete/{id}")
    public String deleteAppointment(@PathVariable Long id) {
        appointmentService.deleteAppointment(id);
        return "redirect:/appointments";
    }
}