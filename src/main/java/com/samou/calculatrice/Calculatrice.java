package com.samou.calculatrice;

/**
 * Operations de base utilisees pour tester la chaine CI.
 */
public class Calculatrice {

    public int additionner(int a, int b) {
        return a + b;
    }

    public int soustraire(int a, int b) {
        return a - b;
    }

    public int multiplier(int a, int b) {
        return a * b;
    }

    public double diviser(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division par zero impossible");
        }
        return (double) (a / b);
    }
}
