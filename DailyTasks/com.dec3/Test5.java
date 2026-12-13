package com.dec3;

class Ticket{
	int tId;
	int tprise;
	String source;
	
	Ticket(){
		System.out.println("This is ticket default constructor");
	}
	Ticket(int tId,int tprise,String source){
		System.out.println(tId+" "+tprise+" "+source);
	}
}
public class Test5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Ticket t1=new Ticket();
		Ticket t2=new Ticket(110,2000,"Mumbai");
	}

}
