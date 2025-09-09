package org.example;

public class SavingsAccount {
    double balance;

    public SavingsAccount(double balance) {
        this.balance = balance;
    }

    public void withdraw(double amount){
        if (balance>=amount){
            balance-=amount;
//            balance-=1;
            System.out.println("Amount withdrawn balance is "+balance);
        }
        else {
            System.out.println("Insufficient balance");
        }
    }
    public void deposit(double amount){
        balance+=amount;
        System.out.println("amount deposited and balance is "+balance);
    }
    public double balance(){
        System.out.println("balance is "+balance);
        return balance;
    }
}
