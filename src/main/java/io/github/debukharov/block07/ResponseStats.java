package io.github.debukharov.block07;


import io.github.debukharov.common.Checks;

public class ResponseStats {
    static int sum(int[] values) {
        int sum = 0;
        for (int i = 0; i < values.length; i++) {
            sum += values[i];
        }
        return sum;
    }

    static double average(int[] values) {
        double result = (double) sum(values) / values.length;
        return result;
    }

    static int countAbove(int[] values, int threshold) {
        int count = 0;
        for (int i = 0; i < values.length; i++) {
            if (values[i] > threshold) {
                count++;
            }
        }
        return count;
    }

    static int maxIndex(int[] values) {
        int maxIndex = 0;
        int maxValue = values[0];
        for (int i = 1; i < values.length; i++) {
            if (values[i] > maxValue) {
                maxIndex = i;
                maxValue = values[i];
            }
        }
        return maxIndex;
    }

    static void reverse(int[] values) {
        int i = 0;
        int j = values.length - 1;
        int temp;

        while (i < j) {
            temp = values[i];
            values[i] = values[j];
            values[j] = temp;
            i++;
            j--;
        }
    }
//    Вынес в отдельный класс Checks
//    static void check(String name, boolean condition) {
//        if (condition) {
//            System.out.println("OK: " + name);
//        } else {
//            System.out.println("FAIL: " + name);
//        }
//    }

    public static void main(String[] args) {
        int[] times = {120, 340, 95, 1200, 210};
        int[] evenArray = {1, 2, 3, 4};
        Checks.check("sum = 1965", sum(times) == 1965);
        Checks.check("average = 393.0", average(times) == 393.0);
        Checks.check("average {1, 2} = 1.5", average(new int[]{1, 2}) == 1.5);
        Checks.check("countAbove 300 = 2", countAbove(times, 300) == 2);
        Checks.check("maxIndex = 3", maxIndex(times) == 3);
        Checks.check("maxIndex = 0", maxIndex(new int[]{5, 1, 2}) == 0);
        Checks.check("maxIndex = 0, когда 2 максимума", maxIndex(new int[]{5, 1, 5}) == 0);

        reverse(times);
        reverse(evenArray);
        Checks.check("после reverse первый = 210", times[0] == 210);
        Checks.check("после reverse последний = 120", times[4] == 120);
        Checks.check("reverse четного массива первый = 4", evenArray[0] == 4);
        Checks.check("reverse четного массива последний = 1", evenArray[3] == 1);
    }
}
