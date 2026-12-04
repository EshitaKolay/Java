package com.nov30;

public class Test2 {
	String name= "Jhon Smith";
	static int age=20;
	void display() {
		String msg="Rain in spain";
		System.out.println(msg);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Test2 e1=new Test2();
		System.out.println("name:"+e1.name);
		System.out.println("Rollnumber:"+age);
		e1.display();
	}

}
