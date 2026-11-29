package io.github.debukharov.block04;

public class Factorial {
    public static void main(String[] args) {
        long n = 21;
        long factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }
        System.out.println(factorial);

    }
}
// Произошло переполнение типа Лонг и мы получили отрицательное число.