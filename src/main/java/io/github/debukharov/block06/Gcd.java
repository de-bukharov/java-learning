package io.github.debukharov.block06;

public class Gcd {

    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = a;
            a = b;
            b = temp % b;
        }
        return a;
    }

    public static void main(String[] args) {

        System.out.println(gcd(48, 18));

    }
}
