package com.dec4;

class Calci{
	
	void add(int a, int b) {
		System.out.println("add:"+(a+b));
	}
	void add(int a, int b, int c) {
		System.out.println("add:"+(a+b));
	}
	void add(int a,String b) {
		System.out.println("add:"+(a+b));
	}
}

public class Test2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calci c= new Calci();
		c.add(10,20);
		c.add(10,20,30);
		c.add(100,"Hello");
	}

}
