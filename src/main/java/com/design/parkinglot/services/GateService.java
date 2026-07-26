package com.design.parkinglot.services;

import com.design.parkinglot.models.Gate;
import com.design.parkinglot.repositories.GateRepository;
import org.springframework.stereotype.Service;

@Service
public class GateService {
    private GateRepository gateRepository;
    public Gate getGate(Long gateId){
        int gate = Math.toIntExact(gateId);
        return gateRepository.getGateById(gate);
    }
}
