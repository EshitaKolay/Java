package com.dec5;

public class Test5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int a[]=new int[2];
			a[4]=100;//error
			System.out.println(a[4]);
			int x=100/0;//error
			System.out.println(x);
			
		}catch(ArithmeticException e) {
			System.out.println(e.getMessage());
		}
		//as soon as the error occur the catch block gets executed which is related to the error
		//and as next line gets skipped in the try block taht's why other catch statements are not executed
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e);
		}
		catch(NullPointerException e) {
			System.out.println(e);
		}

	}

}
