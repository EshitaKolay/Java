package com.dec3;
class Father{
	void disp() {
		System.out.println("This is Father class");
	}
}
class Daughter1 extends Father{
	void show() {
		System.out.println("This is daughter1 class");
	}
}
class Daughter2 extends Father{
	void msg() {
		System.out.println("This is daughter2 class");
	}
}

public class Test8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Daughter1 d1=new Daughter1();
		d1.disp();
		d1.show();
		Daughter2 d2=new Daughter2();
		d2.msg();
		
		}

}
