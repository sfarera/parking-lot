package com.design.parkinglot.repositories;

import com.design.parkinglot.models.Payment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PaymentRepository {
    private List<Payment> payment = new ArrayList<>();

    public List<Payment> getPaymentDetailsByPaymentId(List<Long> paymentId) {
        List<Payment> payments = new ArrayList<>();
        for (Payment payment : payment) {
            int i = 0;
            if (payment.getId() == paymentId.get(i)) {
                payments.add(payment);
            }
        }

        return payments;
    }
}
