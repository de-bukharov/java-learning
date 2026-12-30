package io.github.debukharov.block10;

import java.math.BigDecimal;

public class BankAccount {
    private final String owner;
    private BigDecimal balance = BigDecimal.ZERO;


    public BankAccount(String owner) {
        if (owner == null) {
            throw new IllegalArgumentException("Владелец null");
        }
        if (owner.isBlank()) {
            throw new IllegalArgumentException("Владелец не заполнен");
        }
        this.owner = owner;
    }

    public String getOwner() {
        return owner;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    private void validateAmount(BigDecimal sum) {
        if (sum == null) {
            throw new IllegalArgumentException("Сумма null");
        }
        if (sum.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Сумма нулевая или отрицательная");
        }
    }

    public BigDecimal deposit(BigDecimal sum) {
        validateAmount(sum);
        balance = balance.add(sum);
        return balance;
    }

    public BigDecimal withdraw(BigDecimal sum) {
        validateAmount(sum);
        if (balance.compareTo(sum) < 0) {
            throw new IllegalStateException("Сумма снятия больше чем баланс");
        }
        balance = balance.subtract(sum);
        return balance;
    }
}
