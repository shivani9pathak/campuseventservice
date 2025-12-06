package com.campuseventservice.service;

import com.campuseventservice.model.Event;
import com.campuseventservice.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    private final EventRepository repository;

    public EventService(EventRepository repository) {
        this.repository = repository;
    }

    public List<Event> getAllEvents() {
        return repository.findAll();
    }

    public Event getEvent(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Event createEvent(Event event) {
        return repository.save(event);
    }

    public Event updateEvent(Long id, Event updated) {
        Event event = repository.findById(id).orElse(null);

        if (event == null)
            return null;

        event.setName(updated.getName());
        event.setDescription(updated.getDescription());
        event.setLocation(updated.getLocation());
        event.setDateTime(updated.getDateTime());
        event.setMaxSeats(updated.getMaxSeats());

        return repository.save(event);
    }

    public void deleteEvent(Long id) {
        repository.deleteById(id);
    }
}
