package io.github.debukharov.block08;

import io.github.debukharov.common.Checks;

public class StringTasks {
    static boolean isPalindrome(String s) {
        int first = 0;
        int last = s.length() - 1;
        s = s.toLowerCase();
        boolean b = true;

        while (first < last) {
            if (s.charAt(first) != s.charAt(last)) {
                b = false;
                break;
            }
            first++;
            last--;
        }
        return b;
    }

    static int countChar(String s, char c) {
        int result = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == c) {
                result++;
            }
        }
        return result;
    }

    static void main() {

        Checks.check("Шалаш = true", isPalindrome("Шалаш"));
        Checks.check("abc = false", !isPalindrome("abc"));
        Checks.check("xbcby = false", !isPalindrome("xbcby"));
        Checks.check("a = true", isPalindrome("a"));
        Checks.check(" = true", isPalindrome(""));
        Checks.check("banana, a = 3", countChar("banana", 'a') == 3);
        Checks.check("java, z = 0", countChar("java", 'z') == 0);
    }

}
