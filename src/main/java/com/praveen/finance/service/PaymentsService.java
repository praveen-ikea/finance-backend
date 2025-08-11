package com.praveen.finance.service;

import com.praveen.finance.model.Payments;
import com.praveen.finance.repository.PaymentsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentsService {

    private final PaymentsRepository paymentsRepository;

    @Autowired
    public PaymentsService(PaymentsRepository paymentsRepository) {
        this.paymentsRepository = paymentsRepository;
    }
    public Payments createPayment(Integer userId, Float amount, String date, Float interestRate, String interestType) {
        Payments payments = new Payments();
        payments.setUserId(userId);
        payments.setAmount(amount.doubleValue());
        payments.setDate(date);
        payments.setInterestRate(interestRate);
        payments.setInterestType(interestType);
        return paymentsRepository.save(payments);
    }

    public Payments getPaymentsByUserId(Integer userId) {
        return paymentsRepository.findAll().stream().filter(p -> p.getUserId().equals(userId)).findFirst().orElse(null);
    }
}
