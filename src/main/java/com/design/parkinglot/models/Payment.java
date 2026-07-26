package com.design.parkinglot.models;

import lombok.experimental.SuperBuilder;

import java.util.Date;

@SuperBuilder
public class Payment extends BaseModel {
    private ModeOfPayment modeOfPayment;
    private Double amount;
    private String reference;
    private PaymentStatus paymentStatus;
    private Date dateOfPayment;

}
