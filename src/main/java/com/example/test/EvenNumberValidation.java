package com.example.test;

import org.springframework.stereotype.Component;

@Component
public class EvenNumberValidation {
    private int number;

    public EvenNumberValidation() {
    }

    // JavaBean property
    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    // Instance helper that validates the current 'number' property
    public boolean isEven() {
        return isEven(this.number);
    }

    // Static utility to test evenness
    public static boolean isEven(int n) {
        return n % 2 == 0;
    }

    // Explicit validate method as requested
    public boolean validate(int n) {
        return isEven(n);
    }
}
