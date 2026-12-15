package com.dec5;
interface Hospitalservice{
	void registerPatient(String name);
	void calculateBill(int days);
	void dischargePatient();
}

class GeneeralWard implements Hospitalservice{
	public void registerPatient(String name) {
		System.out.println("General Ward Patients:"+name);
	}
	public void calculateBill(int days) {
		System.out.println("Total:"+days*1000);
	}
	@Override
	public void dischargePatient() {
		// TODO Auto-generated method stub
		System.out.println("General Ward Patients Discharge");
	}
	
}

class ICUWard implements Hospitalservice{
	public void calculateBill(int days) {
		System.out.println("Total:"+days*5000);
	}

	@Override
	public void registerPatient(String name) {
		// TODO Auto-generated method stub
		System.out.println("ICU Ward Patients:"+name);
	}

	@Override
	public void dischargePatient() {
		// TODO Auto-generated method stub
		System.out.println("ICU Ward Patients Discharge");
	}
}

class PrivateWard implements Hospitalservice{

	@Override
	public void registerPatient(String name) {
		// TODO Auto-generated method stub
		System.out.println("Private Ward Patients:"+name);
		
	}

	public void calculateBill(int days) {
		System.out.println("Total:"+days*3000);
	}
	@Override
	public void dischargePatient() {
		// TODO Auto-generated method stub
		System.out.println("Private Ward Patients Discharge");
	}
}
public class Demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		GeneeralWard g=new GeneeralWard();
		g.registerPatient("Jhon");
		g.calculateBill(3);
		g.dischargePatient();
		
		ICUWard i=new ICUWard();
		i.registerPatient("Sam");
		i.calculateBill(6);
		i.dischargePatient();
		
		PrivateWard p=new PrivateWard();
		p.registerPatient("ABC");
		p.calculateBill(5);
		p.dischargePatient();
	}

}
