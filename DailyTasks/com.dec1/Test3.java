package com.dec1;

import java.util.Scanner;

public class Test3 {
	void cal() {
		double a,b;
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter two numbers:");
		a=sc.nextDouble();
		b=sc.nextDouble();
		System.out.println("addtion:"+(a+b));
		System.out.println("subraction:"+(a-b));
		System.out.println("multipy:"+(a*b));
		System.out.println("division:"+(a/b));
		System.out.println("modulo:"+(a%b));
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Test3 obj=new Test3();
		obj.cal();
	}

}
