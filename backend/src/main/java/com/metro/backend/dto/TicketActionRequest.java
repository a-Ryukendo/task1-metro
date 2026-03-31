package com.metro.backend.dto;

import jakarta.validation.constraints.NotBlank;

public class TicketActionRequest {

    @NotBlank(message = "Ticket id is required")
    private String ticketId;

    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }
}
