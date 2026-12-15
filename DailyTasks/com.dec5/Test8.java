
package com.dec5;

import java.util.Scanner;

// Custom exception
class InsufficientBalance extends Exception {
    int id;
    String name;
    int balance;

    public InsufficientBalance(int id, String name, int balance) {
        super("Transaction cancelled due to low balance!");
        this.id = id;
        this.name = name;
        this.balance = balance;
    }
}

class InvalidInput extends Exception {
    InvalidInput(String msg) {
        super(msg);
    }
}

class User {
    int id;
    String name;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println("User ID: " + id);
        System.out.println("User Name: " + name);
    }
}

class Bank {
    int balance = 10000;

    void withdrawal(User u, int amount)
            throws InsufficientBalance, InvalidInput {

        if (amount <= 0) {
            throw new InvalidInput("Enter a valid amount!");
        }
        else if (amount > balance) {
            throw new InsufficientBalance(u.id, u.name, balance);
        }
        else {
            balance -= amount;
            System.out.println("Remaining balance: " + balance);
        }
    }
}

public class Test8 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        User u = new User(101, "Sam Dao");
        Bank b = new Bank();

        u.display();

        System.out.print("Enter withdrawal amount: ");
        int amount = sc.nextInt();

        try {
            b.withdrawal(u, amount);
        }
        catch (InsufficientBalance e) {
            System.out.println(e.getMessage());
            System.out.println("User ID: " + e.id);
            System.out.println("User Name: " + e.name);
            System.out.println("Available balance: " + e.balance);
        }
        catch (InvalidInput e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
