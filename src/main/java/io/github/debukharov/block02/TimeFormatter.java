package io.github.debukharov.block02;

public class TimeFormatter {
    public static void main(String[] args) {
        int time = 3725;
        int hours = time / 3600;
        int min = time % 3600 / 60;
        int sec = time % 60;

        System.out.println(hours + " ч " + min + " мин " + sec + " сек");

    }

}
