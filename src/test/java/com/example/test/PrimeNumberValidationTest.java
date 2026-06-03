package com.example.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PrimeNumberValidationTest {

    @Test
    void testPrimes() {
        assertTrue(PrimeNumberValidation.isPrime(2));
        assertTrue(PrimeNumberValidation.isPrime(3));
        assertTrue(PrimeNumberValidation.isPrime(13));
    }

    @Test
    void testNonPrimes() {
        assertFalse(PrimeNumberValidation.isPrime(0));
        assertFalse(PrimeNumberValidation.isPrime(1));
        assertFalse(PrimeNumberValidation.isPrime(4));
        assertFalse(PrimeNumberValidation.isPrime(100));
    }

    @Test
    void testValidateMethod() {
        PrimeNumberValidation bean = new PrimeNumberValidation();
        bean.setNumber(7);
        assertTrue(bean.isPrime());
        bean.setNumber(8);
        assertFalse(bean.isPrime());
    }
}
