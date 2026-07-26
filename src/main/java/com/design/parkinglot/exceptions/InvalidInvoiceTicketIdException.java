package com.design.parkinglot.exceptions;

import com.design.parkinglot.dtos.CreateInvoiceRequest;

public class InvalidInvoiceTicketIdException extends RuntimeException {
    public InvalidInvoiceTicketIdException() {
        super("Ticket id cannot be null");
    }
}
