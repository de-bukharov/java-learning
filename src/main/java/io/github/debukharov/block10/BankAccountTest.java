package io.github.debukharov.block10;

import io.github.debukharov.common.Checks;

import java.math.BigDecimal;

public class BankAccountTest {
    public static void main(String[] args) {
        BankAccount account;
        BigDecimal balanceBefore;


        account = new BankAccount("Dmitry");
        try {
            Checks.check("Корректное имя", "Dmitry".equals(account.getOwner()));
        } catch (IllegalArgumentException e) {
            Checks.check("Корректное имя", false);
        }


        account = new BankAccount("Dmitry");
        try {
            Checks.check("Начальный баланс 0", account.getBalance().compareTo(new BigDecimal("0")) == 0);
        } catch (IllegalArgumentException e) {
            Checks.check("Начальный баланс 0", false);
        }


        try {
            account = new BankAccount(null);
            Checks.check("Имя null", false);
        } catch (IllegalArgumentException e) {
            Checks.check("Имя null", true);
        }


        try {
            account = new BankAccount("");
            Checks.check("Пустое имя", false);
        } catch (IllegalArgumentException e) {
            Checks.check("Пустое имя", true);
        }


        try {
            account = new BankAccount("  ");
            Checks.check("Имя из пробелов", false);
        } catch (IllegalArgumentException e) {
            Checks.check("Имя из пробелов", true);
        }


        account = new BankAccount("Dmitry");

        try {
            account.deposit(new BigDecimal("1000.50"));
            Checks.check("Пополнение положительной суммой", account.getBalance().compareTo(new BigDecimal("1000.50")) == 0);
        } catch (IllegalArgumentException e) {
            Checks.check("Пополнение положительной суммой", false);
        }


        account = new BankAccount("Dmitry");
        account.deposit(new BigDecimal("500"));
        balanceBefore = account.getBalance();
        try {
            account.deposit(new BigDecimal("-100"));
            Checks.check("Пополнение отрицательной суммой", false);
        } catch (IllegalArgumentException e) {
            Checks.check("Баланс не изменился", account.getBalance().compareTo(balanceBefore) == 0);
            Checks.check("Пополнение отрицательной суммой", true);
        }

        account = new BankAccount("Dmitry");
        try {
            account.deposit(new BigDecimal("0"));
            Checks.check("Нулевая сумма", false);
        } catch (IllegalArgumentException e) {
            Checks.check("Нулевая сумма", true);
        }


        account = new BankAccount("Dmitry");
        try {
            account.deposit(null);
            Checks.check("Пополнение null", false);
        } catch (IllegalArgumentException e) {
            Checks.check("Пополнение null", true);
        }

        try {
            account = new BankAccount("Dmitry");
            account.deposit(new BigDecimal("1000.50"));
            account.withdraw(new BigDecimal("300.25"));
            Checks.check("Корректное снятие", account.getBalance().compareTo(new BigDecimal("700.25")) == 0);
        } catch (IllegalArgumentException e) {
            Checks.check("Корректное снятие", false);
        }

        try {
            account = new BankAccount("Dmitry");
            account.deposit(new BigDecimal("500"));
            account.withdraw(new BigDecimal("500"));
            Checks.check("Снятие всего баланса", account.getBalance().compareTo(new BigDecimal("0")) == 0);
        } catch (IllegalArgumentException e) {
            Checks.check("Снятие всего баланса", false);
        }


        account = new BankAccount("Dmitry");
        account.deposit(new BigDecimal("500"));
        balanceBefore = account.getBalance();
        try {
            account.withdraw(new BigDecimal("800"));
            Checks.check("Недостаточно средств", false);
        } catch (IllegalStateException e) {
            Checks.check("Баланс не изменился", account.getBalance().compareTo(balanceBefore) == 0);
            Checks.check("Недостаточно средств", true);
        }


        account = new BankAccount("Dmitry");
        account.deposit(new BigDecimal("500"));
        balanceBefore = account.getBalance();
        try {
            account.withdraw(new BigDecimal("-100"));
            Checks.check("Снятие отрицательной суммы", false);
        } catch (IllegalArgumentException e) {
            Checks.check("Баланс не изменился", account.getBalance().compareTo(balanceBefore) == 0);
            Checks.check("Снятие отрицательной суммы", true);
        }


        account = new BankAccount("Dmitry");
        account.deposit(new BigDecimal("500"));
        try {
            account.withdraw(new BigDecimal("0"));
            Checks.check("Снятие нулевой суммы", false);
        } catch (IllegalArgumentException e) {
            Checks.check("Снятие нулевой суммы", true);
        }


        account = new BankAccount("Dmitry");
        account.deposit(new BigDecimal("500"));
        try {
            account.withdraw(null);
            Checks.check("Снятие null", false);
        } catch (IllegalArgumentException e) {
            Checks.check("Снятие null", true);
        }


        account = new BankAccount("Dmitry");
        try {
            account.withdraw(new BigDecimal("100"));
            Checks.check("Снятие с пустого счета", false);
        } catch (IllegalStateException e) {
            Checks.check("Снятие с пустого счета", true);
        }
    }
}


