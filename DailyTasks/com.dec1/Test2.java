package com.dec1;

import java.util.Scanner;

public class Test2 {
	int bal=500;
	int withamt=0;
	int depo=0;

	static Scanner sc= new Scanner(System.in);
	void withdraw() {
		System.out.println("Enter amount:");
		withamt=sc.nextInt();
		if(withamt>bal) {
			System.out.println("Insufficient blance amount cant be withdrawn");
		}
		else if(withamt<=0) {
			System.out.println("Incorrect amount entered!");
		}
		else {
			bal-=withamt;
			System.out.println("amount withdrwan:"+withamt);
			System.out.println("Total balance after withdrwal:"+bal);
		}
		
	}
	
	void deposit() {
		System.out.println("Enter amout to deposit:");
		depo=sc.nextInt();
		if(depo<=0) {
			System.out.println("Enter correct amount!");
		}
		else {
			bal+=depo;
			System.out.println(depo+" amount is deposited");
			System.out.println("Amount after deposit:"+bal);
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Test2 s=new Test2();
		int ch=0;

		do {
			System.out.println("options:");
			System.out.println("1 withdarw");
			System.out.println("2 deposit");
			System.out.println("3 Exit");
			System.out.println("Enter your choice:");
			ch=sc.nextInt();
			
			switch(ch) {
			case 1:s.withdraw();
			break;
			case 2:s.deposit();
			break;
			case 3: System.out.println("Exit!");
			break;
			default: System.out.println("Wrong choice!");
			}
			
		}while(ch!=3);
		
		
	}


}
