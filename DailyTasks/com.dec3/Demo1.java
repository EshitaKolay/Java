package com.dec3;

import java.util.Scanner;

public class Demo1 {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		// TODO Auto-generated method stub
		
		int ch=0;
		String name="";
		int id=0;
		int units=0;
		int bill=0;
		
		do {
			System.out.println("=======ELCTRICITY BILL MANAGEMENT=======");
			System.out.println("1.Enter Customer Details.");
			System.out.println("2.Calaculate Electricity bill");
			System.out.println("3.Display Customer Deatils");
			System.out.println("4.Check Electricity consumpsion.");
			System.out.println("5.Exit");
			System.out.println("===================\n");
			System.out.println("Enter Your choice:");
			ch=sc.nextInt();
			
			switch(ch) {
			case 1: {
				System.out.println("Enter your name");
				name=sc.next();
				System.out.println("Enter user id:");
				id=sc.nextInt();
				System.out.println("Enter units conumped:");
				units=sc.nextInt();
				System.out.println("entered details succesfully!");
			};
			break;
			case 2: {
				System.out.println("\n0-100 units:rs.3");
				System.out.println("101-200 units:rs.5");
				System.out.println("201-100 units:rs.7");
				System.out.println("above 300 units:rs.9\n");
							};
			break;
			case 3:{
				System.out.println("Name:"+name);
				System.out.println("userId:"+id);
				System.out.println("units consumed:"+units);
			};
			break;
			case 4: {
				if(units<=100) {
				bill=units*3;
			}
			else if(units<=200) {
				bill=units*5;
			}
			else if(units<=300) {
				bill=units*7;
			}
			else{
				bill=units*9;
			}
			
			System.out.println("User Id:"+id);
			System.out.println("Total amount of bill:"+bill);
			};
			break;
			case 5: System.out.println("Exit the program");
			break;
			default: System.out.println("wrong selection\n");
			}
		}
		while(ch!=5);

	}

}
