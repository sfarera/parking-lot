package com.design.parkinglot.services;


import com.design.parkinglot.dtos.CreateTicketRequest;
import com.design.parkinglot.exceptions.SlotNotAvailableException;
import com.design.parkinglot.models.ParkingSpot;
import com.design.parkinglot.models.SpotStatus;
import com.design.parkinglot.models.Ticket;
import com.design.parkinglot.models.Vehicle;
import com.design.parkinglot.repositories.TicketRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class TicketService {
    private ParkingSpotService parkingSpotService;
    private VehicleService vehicleService;
    private TicketRepository ticketRepository;


    public Ticket createRequest(CreateTicketRequest request) {

        //Allocate a spot
        // if null throw exception
        ParkingSpot parkingSpot = parkingSpotService.allocateSlot(request.getParkingLotId(), request.getVehicleType());
        if (parkingSpot == null) {
            throw new SlotNotAvailableException(request.getVehicleType());
        }
        // Update the spot
        parkingSpot.setSpotStatus(SpotStatus.OCCUPIED);
        // Save it in database
        ParkingSpot updatedSpot = parkingSpotService.update(parkingSpot);

        // Fetch or create
        // if vehicle number and type present, user that
        // Else create a new one
        Vehicle vehicle = vehicleService.findOrCreate(request.getVehiclenumber(), request.getVehicleType());

        // create a ticket and save it
        Ticket ticket = Ticket.builder()
                .entryTime(LocalDateTime.now())
                .parkingSpot(updatedSpot)
                .vehicle(vehicle)
                .entryGateId(request.getEntryGateId())
                .build();
        return ticketRepository.save(ticket);

    }

    public Ticket getTicket(Long ticketId) {
        return ticketRepository.getTicketById(ticketId);
    }
}
