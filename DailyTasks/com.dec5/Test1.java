package com.dec5;

public class Test1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	
		try {
			int a=10/0;//if error it goes to catch block from this line further line wont be display
			System.out.println(a);
		}
		catch(Exception e) {
			System.out.println("deniminator is zero");
		}
		String msg="Hello";
		System.out.println(msg);
		
	}

}
