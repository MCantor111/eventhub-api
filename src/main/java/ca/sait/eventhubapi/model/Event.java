package ca.sait.eventhubapi.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class Event {

    private Long id;
    private String name;
    private String description;
    private BigDecimal ticketPrice;
    private Category category;
    private boolean active;
    private LocalDateTime eventDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private Event() {
        // enforce construction via factories
    }

    public static Event createNew(
            String name,
            String description,
            BigDecimal ticketPrice,
            Category category,
            boolean active,
            LocalDateTime eventDate,
            LocalDateTime now
    ) {
        Event e = new Event();
        e.name = requireNonBlank(name, "name");
        e.description = description;
        e.ticketPrice = requireNonNegative(ticketPrice, "ticketPrice");
        e.category = Objects.requireNonNull(category, "category must not be null");
        e.active = active;
        e.eventDate = Objects.requireNonNull(eventDate, "eventDate must not be null");
        e.createdAt = Objects.requireNonNull(now, "now must not be null");
        e.updatedAt = e.createdAt;
        return e;
    }

    public void assignId(long id) {
        if (id <= 0) throw new IllegalArgumentException("id must be positive");
        if (this.id != null) throw new IllegalStateException("id already assigned");
        this.id = id;
    }

    public void update(
            String name,
            String description,
            BigDecimal ticketPrice,
            Category category,
            boolean active,
            LocalDateTime eventDate,
            LocalDateTime now
    ) {
        this.name = requireNonBlank(name, "name");
        this.description = description;
        this.ticketPrice = requireNonNegative(ticketPrice, "ticketPrice");
        this.category = Objects.requireNonNull(category, "category must not be null");
        this.active = active;
        this.eventDate = Objects.requireNonNull(eventDate, "eventDate must not be null");
        this.updatedAt = Objects.requireNonNull(now, "now must not be null");

        if (createdAt != null && updatedAt.isBefore(createdAt)) {
            throw new IllegalStateException("updatedAt cannot be before createdAt");
        }
    }

    private static String requireNonBlank(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " must not be blank");
        }
        return value.trim();
    }

    private static BigDecimal requireNonNegative(BigDecimal value, String field) {
        if (value == null) throw new IllegalArgumentException(field + " must not be null");
        if (value.compareTo(BigDecimal.ZERO) < 0) throw new IllegalArgumentException(field + " must be >= 0");
        return value;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public BigDecimal getTicketPrice() { return ticketPrice; }
    public Category getCategory() { return category; }
    public boolean isActive() { return active; }
    public LocalDateTime getEventDate() { return eventDate; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}