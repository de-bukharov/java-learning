package io.github.debukharov.block06;

public class Atm {

    static String changeBanknotes(int sum) {
        String text;
        if (sum <= 0 || sum % 100 != 0) {
            text = "Ошибка";
        } else {
            int fiveThousand = sum / 5000;
            int oneThousand = sum % 5000 / 1000;
            int fiveHundred = sum % 5000 % 1000 / 500;
            int oneHundred = sum % 5000 % 1000 % 500 / 100;
            text = ("5000 x" + fiveThousand + " 1000 x" + oneThousand + " 500 x" + fiveHundred + " 100 x" + oneHundred);
        }
        return text;
    }

    public static void main(String[] args) {

        System.out.println(changeBanknotes(7600));


    }
}
