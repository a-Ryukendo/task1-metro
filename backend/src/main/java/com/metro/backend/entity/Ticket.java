package com.metro.backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "tickets")
public class Ticket {

    @Id
    private String ticketId;

    private String sourceStation;

    private String destinationStation;

    private int fare;

    private LocalDateTime createdAt;

    private LocalDateTime expiresAt;

    private LocalDateTime entryUsedAt;

    private LocalDateTime exitUsedAt;

    @Enumerated(EnumType.STRING)
    private TicketStatus status;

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

    public TicketStatus getStatus() {
        return status;
    }

    public void setStatus(TicketStatus status) {
        this.status = status;
    }
}
