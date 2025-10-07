package com.revature.spring;

public class AccountService {

    private TransactionService transactionService;
    private InterestCalculator interestCalculator;

    // Constructor-based Dependency Injection
    public AccountService(TransactionService transactionService, InterestCalculator interestCalculator) {
        this.transactionService = transactionService;
        this.interestCalculator = interestCalculator;
    }

    public void displayData() {
        transactionService.processTransaction();
        double interest = interestCalculator.calculateInterest(1000, 5, 1);
        System.out.println("Calculated Interest: " + interest);
    }

}
