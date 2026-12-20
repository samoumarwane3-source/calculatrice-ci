package com.samou.calculatrice;

public class App {
    public static void main(String[] args) {
        Calculatrice calc = new Calculatrice();
        System.out.println("12 + 30 = " + calc.additionner(12, 30));
        System.out.println("10 / 4 = " + calc.diviser(10, 4));
    }
}
