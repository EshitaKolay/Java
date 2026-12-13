package com.dec3;
class Product{
	int pid;
	String pname;
}
public class Test3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Product p1=new Product();
		
		//value assigning
		p1.pid=101;
		p1.pname="Tshirt";
		//function calling
		System.out.println(p1.pid+" "+p1.pname);
		p1.pid=102;
		p1.pname="Bag";
		System.out.println(p1.pid+" "+p1.pname);
		
	}

}
