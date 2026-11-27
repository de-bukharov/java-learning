package io.github.debukharov.block02;

public class DigitSum {
    public static void main(String[] args) {
        int n = 472;
        int hundreds = n / 100;
        int tens = n / 10 % 10;
        int units = n % 10;

        System.out.println(hundreds + tens + units);

    }

}
