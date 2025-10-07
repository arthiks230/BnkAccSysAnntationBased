package com.revature.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Book Store
Classes: BookService, PaymentService, InvoiceService
BookService depends on the other two.
Spring manages all these dependencies.
 
Order Processing System
Classes: OrderService, ShippingService, PaymentGateway
OrderService needs both ShippingService and PaymentGateway.
Spring manages all these dependencies.
 
Restaurant Management
Classes: OrderService, MenuService, BillingService
OrderService uses MenuService and BillingService.
Spring manages all these dependencies.
 
Bank Account System
Classes: AccountService, TransactionService, InterestCalculator
Spring injects TransactionService and InterestCalculator into AccountService.
Spring manages all these dependencies.
 *
 */

public class App 
{
    public static void main( String[] args )
    {
        // Load the beans.
        ApplicationContext context = new AnnotationConfigApplicationContext(BankProcessingConfig.class);

        //Get Beans
        AccountService accountService = context.getBean(AccountService.class);

        //Use the bean
        accountService.displayData();
    }
}
