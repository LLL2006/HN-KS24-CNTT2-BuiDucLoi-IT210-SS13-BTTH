package com.re.ss13btth.controller;


import com.re.ss13btth.model.entity.Appointment;
import com.re.ss13btth.service.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalTime;

@Controller
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("list", service.getAllWaiting());
        return "list";
    }

    @GetMapping("/add")
    public String form(Model model) {
        model.addAttribute("appointment", new Appointment());
        return "form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("appointment") Appointment a,
                       BindingResult result) {

        // check time
        if (a.getAppointmentTime() != null &&
                a.getAppointmentTime().isBefore(LocalTime.now())) {
            result.rejectValue("appointmentTime", "error",
                    "Thời gian phải ở tương lai");
        }

        if (result.hasErrors()) {
            return "form";
        }

        service.save(a);
        return "redirect:/appointments";
    }

    @GetMapping("/call/{id}")
    public String call(@PathVariable Long id) {
        service.callPatient(id);
        return "redirect:/appointments";
    }
}
