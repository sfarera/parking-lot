package com.design.parkinglot.exceptions;

import com.design.parkinglot.models.VehicleType;

public class SlotNotAvailableException extends RuntimeException {
    public SlotNotAvailableException(VehicleType vehicleType) {
        super("Slot not found for vehicle type : "+vehicleType);
    }
}
