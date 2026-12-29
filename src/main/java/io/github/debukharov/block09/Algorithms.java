package io.github.debukharov.block09;

import io.github.debukharov.common.Checks;

import java.util.Arrays;

public class Algorithms {

    static int indexOf(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (target == arr[i]) {
                return i;
            }
        }
        return -1;
    }

    static int binarySearch(int[] sorted, int target) {
        int low = 0;
        int high = sorted.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (sorted[mid] == target) {
                return mid;
            } else if (sorted[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    static int[] bubbleSort(int[] notSorted) {
        boolean swapped = true;
        while (swapped) {
            swapped = false;
            for (int i = 0; i < notSorted.length - 1; i++) {
                if (notSorted[i] > notSorted[i + 1]) {
                    int temp = notSorted[i + 1];
                    notSorted[i + 1] = notSorted[i];
                    notSorted[i] = temp;
                    swapped = true;
                }
            }
        }
        return notSorted;
    }


    static void main() {
        int[] sortedArr = new int[]{2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
        int[] notSortedArr = new int[]{5, 1, 4, 2};
        int[] bubbleSortedArr = new int[]{1, 2, 4, 5};
        Checks.check("Индекс 0 у значения 2", indexOf(sortedArr, 2) == 0);
        Checks.check("Индекс -1 у несуществующего значения", indexOf(sortedArr, 123) == -1);
        Checks.check("Индекс 9 у значения 91", indexOf(sortedArr, 91) == 9);
        Checks.check("Индекс 9 у значения 91 Бинарный поиск", binarySearch(sortedArr, 91) == 9);
        Checks.check("Массив отсортирован верно", Arrays.equals(bubbleSort(notSortedArr), bubbleSortedArr));
        Checks.check("Индекс 0 у значения 2 Бинарный поиск", binarySearch(sortedArr, 2) == 0);
        Checks.check("Индекс 5 у значения 23 Бинарный поиск", binarySearch(sortedArr, 23) == 5);
        Checks.check("Индекс -1 у значения 4(не существует) Бинарный поиск", binarySearch(sortedArr, 4) == -1);
        Checks.check("Индекс -1 у значения 1(не существует) Бинарный поиск", binarySearch(sortedArr, 1) == -1);
        Checks.check("Индекс -1 у значения 100(не существует) Бинарный поиск", binarySearch(sortedArr, 100) == -1);
        Checks.check("Сортировка массива {4, 3, 1, 5}", Arrays.equals(bubbleSort(new int[]{4, 3, 1, 5}), new int[]{1, 3, 4, 5}));

    }
}
