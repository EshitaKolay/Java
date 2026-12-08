package com.dec1;

import java.util.Scanner;

public class Test7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int no=sc.nextInt();
		int i=1;
		while(i<=10) {
			System.out.println("Table is:"+(no)+"X"+i+"="+(no*i));
			i++;
			}
	}

}
