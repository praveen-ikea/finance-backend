package com.praveen.finance.controller;

import com.praveen.finance.model.Receivables;
import com.praveen.finance.service.ReceivablesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

@Controller
public class ReceivablesQueryResolver {

    private final ReceivablesService receivablesService;

    @Autowired
    public ReceivablesQueryResolver(ReceivablesService receivablesService) {
        this.receivablesService = receivablesService;
    }

    @MutationMapping
    public Receivables createReceivable(@Argument Integer userId, @Argument Float amountPaid, @Argument String amountPaidDate) {
        // Logic to create a receivable can be added here
        // For now, we just return the receivable object as a placeholder
        return receivablesService.createReceivable(userId, amountPaid, amountPaidDate);
    }
}
