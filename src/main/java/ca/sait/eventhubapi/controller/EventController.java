package ca.sait.eventhubapi.controller;

import ca.sait.eventhubapi.dto.EventCreateRequest;
import ca.sait.eventhubapi.dto.EventDTO;
import ca.sait.eventhubapi.dto.EventUpdateRequest;
import ca.sait.eventhubapi.service.EventService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService events;

    public EventController(EventService events) {
        this.events = events;
    }

    @GetMapping
    public List<EventDTO> getAll() {
        return events.getAll();
    }

    @GetMapping("/{id}")
    public EventDTO getById(@PathVariable long id) {
        return events.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EventDTO create(@Valid @RequestBody EventCreateRequest request) {
        return events.create(request);
    }

    @PutMapping("/{id}")
    public EventDTO update(@PathVariable long id, @Valid @RequestBody EventUpdateRequest request) {
        return events.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
        events.delete(id);
    }
}