package io.github.debukharov.block10;

import java.math.BigDecimal;

public class BankAccount {
    private final String owner;
    private BigDecimal balance = BigDecimal.ZERO;


    public BankAccount(String owner) {
        this.owner = owner;
    }

    public String getOwner(){
        return owner;
    }

    public BigDecimal getBalance(){
        return balance;
    }

    public BigDecimal deposit(BigDecimal sum){
        BigDecimal zero  = BigDecimal.ZERO;
        if (sum.compareTo(zero) > 0){
            balance = balance.add(sum);
        }else {
            System.out.println("Ошибка депозита!");
        }
        return balance;
    }

    public BigDecimal withdraw(BigDecimal sum){
        BigDecimal zero  = BigDecimal.ZERO;
        if (sum.compareTo(zero) > 0 && balance.compareTo(sum) >= 0){
            balance = balance.subtract(sum);
        }else {
            System.out.println("Ошибка снятия!");
        }
        return balance;
    }
}

