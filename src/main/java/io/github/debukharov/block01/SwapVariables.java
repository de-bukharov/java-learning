package io.github.debukharov.block01;

public class SwapVariables {
    public static void main(String[] args) {

        int x = 3;
        int y = 7;
        int temp = x;
        x = y;
        y = temp;
        System.out.println(x);
        System.out.println(y);
    }
}
