package com.example.test;

import org.springframework.stereotype.Component;

@Component
public class PrimeNumberValidation {
    private int number;

    public PrimeNumberValidation() {
    }

    // JavaBean property
    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    // Instance helper that validates the current 'number' property
    public boolean isPrime() {
        return isPrime(this.number);
    }

    // Static utility to test primality
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // Explicit validate method as requested
    public boolean validate(int n) {
        return isPrime(n);
    }
}
