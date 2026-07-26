package com.design.parkinglot.services;

import com.design.parkinglot.models.Payment;
import com.design.parkinglot.repositories.PaymentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class PaymentService {
    private PaymentRepository paymentRepository;

    public List<Payment> getPayemtDetail(List<Long> paymentId){
        return paymentRepository.getPaymentDetailsByPaymentId(paymentId);
    }

}
