package com.metro.backend.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import com.metro.backend.dto.BuyTicketRequest;
import com.metro.backend.dto.TicketActionRequest;
import com.metro.backend.dto.TicketResponse;
import com.metro.backend.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping("/buy")
    public TicketResponse buyTicket(@Valid @RequestBody BuyTicketRequest request) {
        return ticketService.buyTicket(request.getSource(), request.getDestination());
    }

    @PostMapping("/entry")
    public TicketResponse validateEntry(@Valid @RequestBody TicketActionRequest request) {
        return ticketService.validateEntry(request.getTicketId());
    }

    @PostMapping("/exit")
    public TicketResponse validateExit(@Valid @RequestBody TicketActionRequest request) {
        return ticketService.validateExit(request.getTicketId());
    }

    @GetMapping("/{ticketId}")
    public TicketResponse getTicket(@PathVariable String ticketId) {
        return ticketService.getTicket(ticketId);
    }
}
