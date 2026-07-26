package com.design.parkinglot.controller;

import com.design.parkinglot.dtos.CreateInvoiceRequest;
import com.design.parkinglot.exceptions.InvalidInvoiceTicketIdException;
import com.design.parkinglot.models.Invoice;
import com.design.parkinglot.services.InvoiceService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@RequestMapping("/api/v1/invoice")
public class InvoiceController {

    private InvoiceService invoiceService;

    public Invoice createInvoice(CreateInvoiceRequest request){
        //validation
        validate(request);
        // transformation
        return invoiceService.checkOut(request);

    }

    private void validate(CreateInvoiceRequest request) {
        if (request.getTickedId()== null){
            throw new InvalidInvoiceTicketIdException();
        }
    }

}
