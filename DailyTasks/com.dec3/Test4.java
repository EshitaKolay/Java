package com.dec3;
class Employee{
	//global parameter for employee class
	int eId;
	String eName;
	int salary;
	
	//constructor creation
	Employee(){//default constructor
		System.out.println("This is default constructor");
	}
	
	//we can't add same constructor with in the class as it might produce error
	//therefore we will pass some parameters
	//parameterized constructor
	Employee(int id, int sal){//Local variables of 
		//must need to initialized with the global variable
		id=eId;
		sal=salary;
		System.out.println("Id:"+id+" "+"Salary:"+sal);
	}
}

public class Test4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//need to call class as its not static
		Employee e1=new Employee();//constructor get called
		Employee e2=new Employee(101,55000);//Parameterized constructor
		//number of constructor created == number of objects called
	}

}
