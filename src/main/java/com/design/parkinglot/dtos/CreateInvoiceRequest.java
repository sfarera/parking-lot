package com.design.parkinglot.dtos;

import com.design.parkinglot.models.VehicleType;
import lombok.Getter;

import java.util.Date;
import java.util.List;

@Getter
public class CreateInvoiceRequest {

    private Long vehicleID;
    private  Long tickedId;
    private Long gateId;
    private Double amount;
    private Date endTime;
    private List<Long> paymentId;

}

