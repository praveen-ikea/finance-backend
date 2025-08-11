package com.praveen.finance.service;

import com.praveen.finance.model.Receivables;
import com.praveen.finance.repository.ReceivablesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReceivablesService {

    private final ReceivablesRepository receivablesRepository;

    @Autowired
    public ReceivablesService(ReceivablesRepository receivablesRepository) {
        this.receivablesRepository = receivablesRepository;
    }

    public Receivables createReceivable(Integer userId, Float amountPaid, String amountPaidDate) {
        Receivables receivables = new Receivables();
        receivables.setUserId(userId);
        receivables.setAmountPaid(amountPaid.doubleValue());
        receivables.setAmountPaidDate(amountPaidDate);
        return receivablesRepository.save(receivables);
    }

    public Receivables getReceivablesByUserId(Integer userId) {
        return receivablesRepository.findAll().stream()
                .filter(r -> r.getUserId().equals(userId))
                .findFirst()
                .orElse(null);
    }
}
