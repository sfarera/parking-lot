package com.design.parkinglot.controller;

import com.design.parkinglot.dtos.CreateTicketRequest;
import com.design.parkinglot.models.Ticket;
import com.design.parkinglot.services.TicketService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/ticket")
public class TicketController {

    private TicketService service;

    @PostMapping
    public Ticket createTicket(@RequestBody CreateTicketRequest request) {
        //Validation
        // Transformation
        return service.createRequest(request);

    }
}
