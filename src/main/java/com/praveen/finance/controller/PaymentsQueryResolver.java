package com.praveen.finance.controller;

import com.praveen.finance.model.Payments;
import com.praveen.finance.service.PaymentsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

@Controller
public class PaymentsQueryResolver {

    private final PaymentsService paymentsService;

    @Autowired
    public PaymentsQueryResolver(PaymentsService paymentsService) {
        this.paymentsService = paymentsService;
    }

    // This class can be used to define GraphQL queries related to payments
    // For example, you can add methods to fetch payments by user ID, date range, etc.
    // Currently, it is empty and can be expanded as needed for payment-related queries

    @MutationMapping
    public Payments createPayment(@Argument Integer userId, @Argument Float amount, @Argument String date, @Argument Float interestRate, @Argument String interestType) {
        // Logic to create a payment can be added here
        //userId: ID!, amount: Float, date: String, interestRate: Float, interestType: S
        // For now, we just return the payment object as a placeholder
        return paymentsService.createPayment(userId, amount, date, interestRate, interestType);
    }

}
