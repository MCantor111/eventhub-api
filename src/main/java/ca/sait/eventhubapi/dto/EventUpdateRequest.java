package ca.sait.eventhubapi.dto;

import ca.sait.eventhubapi.model.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class EventUpdateRequest {

    @NotBlank
    private String name;

    private String description;

    @NotNull
    @PositiveOrZero
    private BigDecimal ticketPrice;

    @NotNull
    private Category category;

    @NotNull
    private Boolean active;

    @NotNull
    private LocalDateTime eventDate;

    public EventUpdateRequest() {}

    public String getName() { return name; }
    public String getDescription() { return description; }
    public BigDecimal getTicketPrice() { return ticketPrice; }
    public Category getCategory() { return category; }
    public Boolean getActive() { return active; }
    public LocalDateTime getEventDate() { return eventDate; }
}