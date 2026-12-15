package com.dec5;

public class Test3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int a[]=new int[5];
			
			a[6]=100;
			System.out.println(a[6]);
		}catch(Exception e) {
			e.printStackTrace();
		}
		System.out.println("Hello");
	}

}
