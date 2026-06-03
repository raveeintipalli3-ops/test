package com.example.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EvenNumberValidationTest {

    @Test
    void testEvens() {
        assertTrue(EvenNumberValidation.isEven(2));
        assertTrue(EvenNumberValidation.isEven(0));
        assertTrue(EvenNumberValidation.isEven(-4));
    }

    @Test
    void testOdds() {
        assertFalse(EvenNumberValidation.isEven(1));
        assertFalse(EvenNumberValidation.isEven(-3));
    }

    @Test
    void testBean() {
        EvenNumberValidation bean = new EvenNumberValidation();
        bean.setNumber(6);
        assertTrue(bean.isEven());
        bean.setNumber(7);
        assertFalse(bean.isEven());
    }
}
