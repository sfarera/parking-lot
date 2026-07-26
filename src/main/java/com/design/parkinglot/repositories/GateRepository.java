package com.design.parkinglot.repositories;

import com.design.parkinglot.models.Gate;

import java.util.ArrayList;
import java.util.List;

public class GateRepository {
    List<Gate> gates = new ArrayList<>();

    public Gate getGateById(int gateId){
    return gates.get(gateId);
    }
}
