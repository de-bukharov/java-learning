package io.github.debukharov.block06;

public class CountDigits {

    static int countDigits(long n) {
        int count = 0;
        if (n == 0) {
            return 1;
        } else {
            while (n != 0) {
                n = n / 10;
                ++count;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countDigits(-520));

    }
}
