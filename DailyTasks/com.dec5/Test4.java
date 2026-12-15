package com.dec5;
//at a time only one exception is handle by try catch

public class Test4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int a[]=new int[3];
			a[4]=100;
			System.out.println(a[4]);
			
			String name=null;
			System.out.println(name.length());
			
			int x=10/0;
			System.out.println(x);
		}
		catch(Exception e) {
			//the first exception to be catch gets execute and the program gets terminated
			System.out.println(e.getMessage());
		}

	}

}
