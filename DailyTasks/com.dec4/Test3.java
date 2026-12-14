package com.dec4;

//Multilevel inheritance with mt
class Person{
	void details(String name) {
		System.out.println("Person name:"+name);
	}
}
class Employee1 extends Person{
	void details(String name) {
		super.details("Sam Dao");
		System.out.println("Employee name:"+name);
	}
}
class Company extends Employee1{
	void details(String name) {
		super.details("Jhon");
		System.out.println("Company Name:"+name);
	}
}
public class Test3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Company c=new Company();
		c.details("Anudip");
	}

}
