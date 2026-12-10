package com.dec2;

import java.util.Scanner;

public class Test2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter Array Size:");
		int size=sc.nextInt();
		int a[]=new int[size];
		System.out.println("Enter the array size:");
		for(int i=0;i<size;i++) {
			a[i]=sc.nextInt();
		}
		System.out.println("Array elements are:");
		for(int i=0;i<size;i++) {
			System.out.print(a[i]+" ");
		}
		System.out.println();
	}

}
