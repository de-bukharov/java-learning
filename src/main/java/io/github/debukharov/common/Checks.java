package io.github.debukharov.common;

public class Checks {
    public static void check(String name, boolean condition) {
        if (condition) {
            System.out.println("OK: " + name);
        } else {
            System.out.println("FAIL: " + name);
        }
    }
}
