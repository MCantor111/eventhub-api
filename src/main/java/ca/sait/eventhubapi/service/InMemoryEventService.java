package ca.sait.eventhubapi.service;

import ca.sait.eventhubapi.dto.EventCreateRequest;
import ca.sait.eventhubapi.dto.EventDTO;
import ca.sait.eventhubapi.dto.EventUpdateRequest;
import ca.sait.eventhubapi.exception.EventNotFoundException;
import ca.sait.eventhubapi.model.Event;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class InMemoryEventService implements EventService {

    private final Map<Long, Event> store = new ConcurrentHashMap<>();
    private final AtomicLong ids = new AtomicLong(0);

    @Override
    public List<EventDTO> getAll() {
        List<EventDTO> out = new ArrayList<>();
        for (Event e : store.values()) {
            out.add(toDTO(e));
        }
        out.sort(Comparator.comparing(EventDTO::getId));
        return out;
    }

    @Override
    public EventDTO getById(long id) {
        Event e = store.get(id);
        if (e == null) throw new EventNotFoundException(id);
        return toDTO(e);
    }

    @Override
    public EventDTO create(EventCreateRequest request) {
        LocalDateTime now = LocalDateTime.now();
        Event e = Event.createNew(
                request.getName(),
                request.getDescription(),
                request.getTicketPrice(),
                request.getCategory(),
                request.getActive(),
                request.getEventDate(),
                now
        );

        long id = ids.incrementAndGet();
        e.assignId(id);
        store.put(id, e);
        return toDTO(e);
    }

    @Override
    public EventDTO update(long id, EventUpdateRequest request) {
        Event e = store.get(id);
        if (e == null) throw new EventNotFoundException(id);

        e.update(
                request.getName(),
                request.getDescription(),
                request.getTicketPrice(),
                request.getCategory(),
                request.getActive(),
                request.getEventDate(),
                LocalDateTime.now()
        );
        return toDTO(e);
    }

    @Override
    public void delete(long id) {
        Event removed = store.remove(id);
        if (removed == null) throw new EventNotFoundException(id);
    }

    private static EventDTO toDTO(Event e) {
        return new EventDTO(
                e.getId(),
                e.getName(),
                e.getDescription(),
                e.getTicketPrice(),
                e.getCategory(),
                e.isActive(),
                e.getEventDate(),
                e.getCreatedAt(),
                e.getUpdatedAt()
        );
    }
}