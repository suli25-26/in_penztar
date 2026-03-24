package com.example;

public class Money {
    int amount;
    public void transfer(int amount) {
        int tmp = this.amount;
        if((tmp-amount)<0) {
            throw new InsufficientFundsException("Túl kevés pénz!");
        }
        if(amount<0) {
            throw new InvalidAmountException("Nem lehet negatív szám");
        }
        this.amount -= amount;
    }
}
