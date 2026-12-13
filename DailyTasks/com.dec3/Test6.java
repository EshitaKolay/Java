package com.dec3;
class Company{
	String cname="Accenture";
	String address="Airoli";
}

class EmployeeApp extends Company{
	String ename="Jhon Smith";
	String designation="Team Leader";
}

public class Test6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EmployeeApp c=new EmployeeApp();
		System.out.println(c.cname+" "+c.address+" "+c.ename+" "+c.designation);
	}

}
