package com.dec4;

abstract class Area{
	abstract void show();// abstract method
	//body can't be declare here 
	//non abstract method
	void add() {
		System.out.println("add method");
	}
}
class Rectangle extends Area{
	int l,b;
	void show() {
		System.out.println("Show method");
	}
	
}
public class Test6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//cant create object of abstract class
		//Area a= new Area();

	}

}
