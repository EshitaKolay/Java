package com.dec5;

public class Test6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//simplest way 
		try {
			int a[]=new int[3];
			a[4]=100;
			System.out.println(a[4]);
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		try {
			String name=null;
			System.out.println(name.length());
		}
		catch(NullPointerException e) {
			System.out.println(e.getMessage());
		}
		try {
			int x=10/0;
			System.out.println(x);
		}catch(ArithmeticException e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println("GoodMorning");
	}

}
