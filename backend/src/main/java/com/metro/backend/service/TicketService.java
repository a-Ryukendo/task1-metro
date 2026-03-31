package com.metro.backend.service;

import com.metro.backend.dto.TicketResponse;
import com.metro.backend.entity.Ticket;
import com.metro.backend.entity.TicketStatus;
import com.metro.backend.exception.BadRequestException;
import com.metro.backend.exception.NotFoundException;
import com.metro.backend.repository.TicketRepository;
import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final StationService stationService;

    public TicketService(TicketRepository ticketRepository, StationService stationService) {
        this.ticketRepository = ticketRepository;
        this.stationService = stationService;
    }

    @Transactional
    public TicketResponse buyTicket(String sourceStation, String destinationStation) {
        String source = stationService.normalize(sourceStation);
        String destination = stationService.normalize(destinationStation);
        int fare = stationService.calculateFare(source, destination);

        LocalDateTime now = LocalDateTime.now();
        Ticket ticket = new Ticket();
        ticket.setTicketId(generateTicketId());
        ticket.setSourceStation(source);
        ticket.setDestinationStation(destination);
        ticket.setFare(fare);
        ticket.setCreatedAt(now);
        ticket.setExpiresAt(now.plusHours(18));
        ticket.setStatus(TicketStatus.NEW);

        ticketRepository.save(ticket);
        return toResponse(ticket, "Ticket purchased successfully");
    }

    @Transactional
    public TicketResponse validateEntry(String ticketId) {
        Ticket ticket = getActiveTicket(ticketId);

        if (ticket.getStatus() != TicketStatus.NEW) {
            throw new BadRequestException("Entry already used or ticket is not valid for entry");
        }

        ticket.setEntryUsedAt(LocalDateTime.now());
        ticket.setStatus(TicketStatus.ENTERED);
        ticketRepository.save(ticket);

        return toResponse(ticket, "Entry validated");
    }

    @Transactional
    public TicketResponse validateExit(String ticketId) {
        Ticket ticket = getActiveTicket(ticketId);

        if (ticket.getStatus() == TicketStatus.NEW) {
            throw new BadRequestException("Entry must be validated before exit");
        }
        if (ticket.getStatus() != TicketStatus.ENTERED) {
            throw new BadRequestException("Exit already used or ticket is not valid for exit");
        }

        ticket.setExitUsedAt(LocalDateTime.now());
        ticket.setStatus(TicketStatus.COMPLETED);
        ticketRepository.save(ticket);

        return toResponse(ticket, "Exit validated");
    }

    public TicketResponse getTicket(String ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId.trim())
            .orElseThrow(() -> new NotFoundException("Ticket not found"));

        markExpiredIfNeeded(ticket);
        return toResponse(ticket, "Ticket details fetched");
    }

    private Ticket getActiveTicket(String ticketId) {
        if (ticketId == null || ticketId.isBlank()) {
            throw new BadRequestException("Ticket id is required");
        }

        Ticket ticket = ticketRepository.findById(ticketId.trim())
            .orElseThrow(() -> new NotFoundException("Ticket not found"));

        markExpiredIfNeeded(ticket);
        if (ticket.getStatus() == TicketStatus.EXPIRED) {
            throw new BadRequestException("Ticket has expired");
        }
        if (ticket.getStatus() == TicketStatus.COMPLETED) {
            throw new BadRequestException("Ticket already used for entry and exit");
        }
        return ticket;
    }

    private void markExpiredIfNeeded(Ticket ticket) {
        if (ticket.getStatus() != TicketStatus.COMPLETED
            && ticket.getStatus() != TicketStatus.EXPIRED
            && LocalDateTime.now().isAfter(ticket.getExpiresAt())) {
            ticket.setStatus(TicketStatus.EXPIRED);
            ticketRepository.save(ticket);
        }
    }

    private String generateTicketId() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 16).toUpperCase();
    }

    private TicketResponse toResponse(Ticket ticket, String message) {
        TicketResponse response = new TicketResponse();
        response.setTicketId(ticket.getTicketId());
        response.setSourceStation(ticket.getSourceStation());
        response.setDestinationStation(ticket.getDestinationStation());
        response.setFare(ticket.getFare());
        response.setStatus(ticket.getStatus());
        response.setCreatedAt(ticket.getCreatedAt());
        response.setExpiresAt(ticket.getExpiresAt());
        response.setEntryUsedAt(ticket.getEntryUsedAt());
        response.setExitUsedAt(ticket.getExitUsedAt());
        response.setMessage(message);
        return response;
    }
}
