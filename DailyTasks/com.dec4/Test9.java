package com.dec4;
interface Payment{
	void doPayment(int amount);
}
class Gpay implements Payment{

	@Override
	public void doPayment(int amount) {
		System.out.println("Doing payment using Google Pay:"+amount+"rs.");
		
	}
	
}
class Paytm implements Payment{

	@Override
	public void doPayment(int amount) {
		System.out.println("Doing payment using Pay tym :"+amount+"rs.");
		
	}
	
}

class PhonePay implements Payment{

	@Override
	public void doPayment(int amount) {
		System.out.println("Doing payment using Phone  Pay:"+amount+"rs.");
		
	}
	
}

public class Test9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Gpay g=new Gpay();
		
		Paytm p= new Paytm();
		
		PhonePay pp=new PhonePay();
		
		g.doPayment(2000);

		p.doPayment(59000);
		
		pp.doPayment(5000);

	}

}
