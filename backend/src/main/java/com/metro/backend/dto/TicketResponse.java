package com.metro.backend.dto;

import com.metro.backend.entity.TicketStatus;
import java.time.LocalDateTime;

public class TicketResponse {

    private String ticketId;
    private String sourceStation;
    private String destinationStation;
    private int fare;
    private TicketStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime expiresAt;
    private LocalDateTime entryUsedAt;
    private LocalDateTime exitUsedAt;
    private String message;

    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public String getSourceStation() {
        return sourceStation;
    }

    public void setSourceStation(String sourceStation) {
        this.sourceStation = sourceStation;
    }

    public String getDestinationStation() {
        return destinationStation;
    }

    public void setDestinationStation(String destinationStation) {
        this.destinationStation = destinationStation;
    }

    public int getFare() {
        return fare;
    }

    public void setFare(int fare) {
        this.fare = fare;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public void setStatus(TicketStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }

    public LocalDateTime getEntryUsedAt() {
        return entryUsedAt;
    }

    public void setEntryUsedAt(LocalDateTime entryUsedAt) {
        this.entryUsedAt = entryUsedAt;
    }

    public LocalDateTime getExitUsedAt() {
        return exitUsedAt;
    }

    public void setExitUsedAt(LocalDateTime exitUsedAt) {
        this.exitUsedAt = exitUsedAt;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
