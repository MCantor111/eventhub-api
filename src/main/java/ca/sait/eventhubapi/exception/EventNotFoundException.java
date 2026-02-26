package ca.sait.eventhubapi.exception;

public class EventNotFoundException extends RuntimeException {

    public EventNotFoundException(long id) {
        super("Event not found: id=" + id);
    }
}