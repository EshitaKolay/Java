package com.nov30;

import java.util.Scanner;

public class Voting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc= new Scanner(System.in);
		System.out.println("Enter your name:");
		String pname=sc.next();
		System.out.println("Enter Your age");
		int age = sc.nextInt();
		
		if(age>=18) {
			System.out.println(pname+" is eligible to vote");
		}
		else {
			System.out.println(pname+" is not eligible to vote");
		}
	}

}
