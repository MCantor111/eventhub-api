package ca.sait.eventhubapi.service;

import ca.sait.eventhubapi.dto.EventCreateRequest;
import ca.sait.eventhubapi.dto.EventDTO;
import ca.sait.eventhubapi.dto.EventUpdateRequest;

import java.util.List;

public interface EventService {

    List<EventDTO> getAll();

    EventDTO getById(long id);

    EventDTO create(EventCreateRequest request);

    EventDTO update(long id, EventUpdateRequest request);

    void delete(long id);
}