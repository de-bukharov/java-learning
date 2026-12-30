package io.github.debukharov.block10;

import io.github.debukharov.common.Checks;

import java.math.BigDecimal;

public class BankAccountTest {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Dmitry");

        Checks.check("Создание счета", account.getBalance().compareTo(new BigDecimal("0")) == 0);

        account.deposit(new BigDecimal("1000.50"));

        Checks.check("Пополнение на 1000.50", account.getBalance().compareTo(new BigDecimal("1000.50")) == 0);

        account.withdraw(new BigDecimal("300.25"));

        Checks.check("Снятие 300.25", account.getBalance().compareTo(new BigDecimal("700.25")) == 0);

        account.withdraw(new BigDecimal("800"));

        Checks.check("Снятие 800", account.getBalance().compareTo(new BigDecimal("700.25")) == 0);

        account.deposit(new BigDecimal("-500"));

        Checks.check("Пополнение на -500", account.getBalance().compareTo(new BigDecimal("700.25")) == 0);

        account.deposit(new BigDecimal("0"));

        Checks.check("Пополнение на 0", account.getBalance().compareTo(new BigDecimal("700.25")) == 0);

        account.withdraw(new BigDecimal("-100"));

        Checks.check("Снятие -100", account.getBalance().compareTo(new BigDecimal("700.25")) == 0);

        account.withdraw(new BigDecimal("0"));

        Checks.check("Снятие 0", account.getBalance().compareTo(new BigDecimal("700.25")) == 0);

        account.withdraw(new BigDecimal("700.25"));

        Checks.check("Снятие 700.25", account.getBalance().compareTo(new BigDecimal("0")) == 0);

        account.withdraw(new BigDecimal("100"));

        Checks.check("Снятие 100 с пустого счета", account.getBalance().compareTo(new BigDecimal("0")) == 0);





    }
}
