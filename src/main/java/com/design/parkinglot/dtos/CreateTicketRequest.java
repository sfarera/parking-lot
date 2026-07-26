package com.design.parkinglot.dtos;


import com.design.parkinglot.models.VehicleType;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CreateTicketRequest {

    private Long parkingLotId;
    private String vehiclenumber;
    private VehicleType vehicleType;
    private Long entryGateId; // Gate
    private Long issuerId;// Parking operator

}
