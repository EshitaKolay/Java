package com.nov30;

import java.util.Scanner;

public class Atm {

	String accholdername="Jhon Smith";
	int cbalance=500;
	
	void deposit(int amount) {
		cbalance=cbalance+amount;
		System.out.println("Balance after deposit:"+cbalance);
	}
	
	void withdraw(int amount) {
		if (cbalance<amount) {
			System.out.println("balance insufisient");
		}
		else{
			System.out.println(amount+"deposited");
		}
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		Atm s1=new Atm();
		System.out.println("Enter amount:");
		int amount = sc.nextInt();
		
		s1.withdraw(amount);
		s1.deposit(amount);
		
	}

}
