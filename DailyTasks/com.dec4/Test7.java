package com.dec4;
abstract class A{
	abstract void disp();
	void hi(){
		System.out.println("Hello");
	}
}
abstract class B extends A{
	abstract void msg();
}
abstract class C extends B{
	abstract void ring();
}

class D extends C{
	
	@Override
	void ring() {
		// TODO Auto-generated method stub
		System.out.println("ringing....");
	}
	@Override
	void msg() {
		// TODO Auto-generated method stub
		System.out.println("message");
	}
	@Override
	void disp() {
		// TODO Auto-generated method stub
		System.out.println("disp");
	}
}

//at a time only one abstract class can be extend

public class Test7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		D d1=new D();
		
		d1.disp();
		d1.ring();
		d1.msg();
		d1.hi();
	}

}
