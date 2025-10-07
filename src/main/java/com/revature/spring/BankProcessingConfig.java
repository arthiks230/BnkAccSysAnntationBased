package com.revature.spring;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BankProcessingConfig {

    @Bean
    public TransactionService transactionService() {
        return new TransactionService();
    }

    @Bean
    public InterestCalculator interestCalculator() {
        return new InterestCalculator();
    }

    @Bean
    public AccountService accountService() {
        return new AccountService(transactionService(), interestCalculator());
    }

}
