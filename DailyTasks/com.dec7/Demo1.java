package com.dec7;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;
//take Sacnner class and add in list and sort data and clear data
public class Demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String>names=new ArrayList<String>(); 
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of elements:");
		int n=sc.nextInt();
			for(int i=0;i<n;i++) {
				System.out.println("Enter name:");
				String a=sc.next();
				names.add(a);
			}
			System.out.println(names);
	
			Collections.sort(names);
			System.out.println("Data after sorting:");
			System.out.println(names);
			
			names.clear();
			System.out.println("Data after clear:");
			System.out.println(names);
			
	}

}
