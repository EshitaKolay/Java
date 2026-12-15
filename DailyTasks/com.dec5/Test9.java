package com.dec5;

public class Test9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int a=100/0;
			System.out.println(a);
		}catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			String m="Welcome to Exception handling";
			System.out.println(m);
		}
	}

}
