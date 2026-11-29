package io.github.debukharov.block05;

public class MaxUnit {
    static int max(int a, int b, int c) {
        int result;
        if (a >= b && a >= c) {
            result = a;
        } else if (b >= a && b >= c) {
            result = b;
        } else {
            result = c;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(max(1, 3, 2));
    }
}
