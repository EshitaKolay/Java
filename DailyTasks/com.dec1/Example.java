package com.dec1;

import java.util.Scanner;

public class Example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Choice:");
		
		int ch=sc.nextInt();
		
		switch(ch) {
		
		case 1:
			System.out.println("Planning");
		break;
		case 2:
			System.out.println("Analyzing");
		break;
		case 3:
			System.out.println("Designing");
		break;
		case 4:
			System.out.println("Coding");
		break;
		case 5:
			System.out.println("Deploying");
		break;
		case 6:
			System.out.println("Testing");
		break;
		default:
			System.out.println("Wrong choice!!!");
			
		}

	}

}
