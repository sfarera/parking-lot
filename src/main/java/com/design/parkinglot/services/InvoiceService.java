package com.design.parkinglot.services;

import com.design.parkinglot.dtos.CreateInvoiceRequest;
import com.design.parkinglot.models.Invoice;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class InvoiceService {
    private TicketService ticketService;
    private GateService gateService;
    private PaymentService paymentService;
    private ParkingSpotService parkingSpotService;

    // Task 2
    public Invoice checkOut(CreateInvoiceRequest request) {
        Invoice invoice = transform(request);
        //Request DTO

        //Validations
        //Which other entities to update? - Slot

        // How do you calculate fees (in an extensible manner)
        return null;

    }

    private Invoice transform(CreateInvoiceRequest request) {
        Invoice invoice = Invoice.builder()
                .endTime(request.getEndTime())
                .ticket(ticketService.getTicket(request.getTickedId()))
                .amount(request.getAmount())
                .exitGate(gateService.getGate(request.getGateId()))
                .payments(paymentService.getPayemtDetail(request.getPaymentId()))
                .build();

        return invoice;
    }
}
