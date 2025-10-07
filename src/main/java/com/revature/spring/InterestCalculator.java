package com.revature.spring;

public class InterestCalculator {

    public double calculateInterest(double principal, double rate, int time) {
        return (principal * rate * time) / 100;
    }

}
