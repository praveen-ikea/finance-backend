package com.praveen.finance.model;

public record AllDetails(User user,
                         Payments payments,
                         Receivables receivables,
                         Double interestToBePaid,
                         String targetDateOfInterest) {
}
