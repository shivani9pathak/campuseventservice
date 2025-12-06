package com.campuseventservice.controller;

import com.campuseventservice.model.Registration;
import com.campuseventservice.service.RegistrationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/registrations")
public class RegistrationController {

    private final RegistrationService service;

    public RegistrationController(RegistrationService service) {
        this.service = service;
    }

    @PostMapping("/{eventId}/register")
    public Registration register(@PathVariable Long eventId, @RequestBody Map<String, String> body) {
        return service.register(eventId, body.get("studentId"));
    }

    @PostMapping("/{registrationId}/cancel")
    public Registration cancelRegistration(@PathVariable Long registrationId) {
        return service.cancel(registrationId);
    }

    @GetMapping("/event/{eventId}")
    public List<Registration> getEventRegistrations(@PathVariable Long eventId) {
        return service.getEventRegistrations(eventId);
    }

    @GetMapping("/student/{studentId}")
    public List<Registration> getStudentRegistrations(@PathVariable String studentId) {
        return service.getStudentRegistrations(studentId);
    }
}
