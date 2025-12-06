package com.campuseventservice.service;

import com.campuseventservice.model.Registration;
import com.campuseventservice.repository.RegistrationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RegistrationService {

    private final RegistrationRepository repo;

    public RegistrationService(RegistrationRepository repo) {
        this.repo = repo;
    }

    public Registration register(Long eventId, String studentId) {
        Registration registration = new Registration();
        registration.setEventId(eventId);
        registration.setStudentId(studentId);
        registration.setStatus("REGISTERED");
        registration.setRegisteredAt(LocalDateTime.now());

        return repo.save(registration);
    }

    public Registration cancel(Long registrationId) {
        Registration reg = repo.findById(registrationId).orElse(null);
        if (reg == null)
            return null;

        reg.setStatus("CANCELLED");
        return repo.save(reg);
    }

    public List<Registration> getEventRegistrations(Long eventId) {
        return repo.findByEventId(eventId);
    }

    public List<Registration> getStudentRegistrations(String studentId) {
        return repo.findByStudentId(studentId);
    }
}
