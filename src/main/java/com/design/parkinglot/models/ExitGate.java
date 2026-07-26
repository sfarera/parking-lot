package com.design.parkinglot.models;

import lombok.Getter;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@Getter
public class ExitGate extends Gate{
    private PaymentCounter paymentCounter;

}
