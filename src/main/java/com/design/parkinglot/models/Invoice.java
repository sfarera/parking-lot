package com.design.parkinglot.models;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@SuperBuilder
@Getter
@Setter
public class Invoice extends BaseModel{
    private Date endTime;
    private Ticket ticket;
    private Double amount;
    private Gate exitGate;
    private List<Payment>payments = new ArrayList<>();
}
