package com.dec8;
class A{
	void disp() {
		System.out.println("This is class Parent class");
	}
}
class B extends A{
	void show() {
		System.out.println("This is child class");
	}
}
public class Test4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		B c=new B();
		c.disp();
		c.show();
		
	}

}
