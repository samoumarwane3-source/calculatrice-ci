package com.samou.calculatrice;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatriceTest {

    private Calculatrice calc;

    @BeforeEach
    void setUp() {
        calc = new Calculatrice();
    }

    @Test
    void additionDeDeuxEntiers() {
        assertEquals(42, calc.additionner(12, 30));
    }

    @Test
    void soustraction() {
        assertEquals(5, calc.soustraire(12, 7));
    }

    @Test
    void multiplication() {
        assertEquals(36, calc.multiplier(6, 6));
    }

    @Test
    void division() {
        assertEquals(2.5, calc.diviser(10, 4), 0.0001);
    }

    @Test
    void divisionParZeroLeveUneException() {
        assertThrows(ArithmeticException.class, () -> calc.diviser(5, 0));
    }
}
