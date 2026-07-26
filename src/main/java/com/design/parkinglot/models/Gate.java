package com.design.parkinglot.models;


import lombok.Getter;
import lombok.experimental.SuperBuilder;
@Getter
@SuperBuilder
public abstract class Gate extends BaseModel{
private int gateNumber;
private ParkingOperator operator;
}
