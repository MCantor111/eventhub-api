package ca.sait.eventhubapi.dto;

import ca.sait.eventhubapi.model.Category;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EventDTO {

    private Long id;
    private String name;
    private String description;
    private BigDecimal ticketPrice;
    private Category category;
    private Boolean active;
    private LocalDateTime eventDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public EventDTO() {}

    public EventDTO(
            Long id,
            String name,
            String description,
            BigDecimal ticketPrice,
            Category category,
            Boolean active,
            LocalDateTime eventDate,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.ticketPrice = ticketPrice;
        this.category = category;
        this.active = active;
        this.eventDate = eventDate;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public BigDecimal getTicketPrice() { return ticketPrice; }
    public Category getCategory() { return category; }
    public Boolean getActive() { return active; }
    public LocalDateTime getEventDate() { return eventDate; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}