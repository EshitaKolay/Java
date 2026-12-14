package com.dec4;
abstract class Employee{
	int eId;
	abstract void calculateSalary();
	void displayEmployee(int eId,String ename) {
		System.out.println("Employee Id"+eId+"\nEmplyee name:"+ename);
	}
}
class FullTimeEmployee extends Employee{
	int Msalary=5000;
	void calculateSalary() {
		System.out.println("Full time Employee salary:"+Msalary);
	}
}

class partTimeEmployee extends Employee{
	int noofhoure=4;
	int hourlypay=500;
	void calculateSalary() {
		System.out.println("Part-Time Employee:");
	}
}
public class Demo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		FullTimeEmployee f=new FullTimeEmployee();
		f.displayEmployee(101,"Jhon Smith");
		f.calculateSalary();
	}

}
