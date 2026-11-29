package io.github.debukharov.block05;

public class UnitTest {
    static boolean isLeapYear(int year) {
        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
            return true;
        } else {
            return false;
        }
    }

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

    static void check(String name, boolean condition) {
        if (condition) {
            System.out.println("OK: " + name);
        } else {
            System.out.println("FAIL: " + name);
        }
    }


    public static void main(String[] args) {
        check("1900 не високосный", !isLeapYear(1900));
        check("2000 високосный", isLeapYear(2000));
        check("Большее число 10", max(1,10,3) == 10);
        check("Два максимума", max(1,9,9) == 9);
        check("Все числи равны", max(19,19,19) == 19);
    }
}
