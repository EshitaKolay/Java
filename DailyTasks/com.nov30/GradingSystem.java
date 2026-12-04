package com.nov30;

import java.util.Scanner;

public class GradingSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);

		System.out.println("Enter name:");
		String name=sc.next();
		System.out.println("Enter 3 subject marks");
		int m1=sc.nextInt(),m2=sc.nextInt(),m3=sc.nextInt();
		int total=m1+m2+m3;
		double avg=total/3;
		System.out.println("Student name:"+name+"\n total:"+total+"\n avg:"+avg);
		System.out.println("Grade:");
		if(avg>=90) {
			System.out.println("A");
		}
		else if(avg>75) {
			System.out.println("B");
		}
		else if(avg>60) {
			System.out.println("C");
		}
		else {
			System.out.println("F");
		}
	}

}
