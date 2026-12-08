package com.dec1;

import java.util.Scanner;

public class Test10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter numbers want to add:");
		
		int n=sc.nextInt();
		
		int sum=0;
		int i=1;
		
		while(i<=n) {
			sum=sum+i;
			i++;
		}
		System.out.println("Sum:"+sum);
	}

}
