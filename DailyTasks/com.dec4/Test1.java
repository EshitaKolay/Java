package com.dec4;
//storing class which has different data type as an object in an array
class Product{
	int pid;
	String pname;
	int prise;
	int quantity;
	//constructor
	public Product(int pid, String pname, int prise, int quantity) {
		super();//optional use
		this.pid = pid;
		this.pname = pname;
		this.prise = prise;
		this.quantity = quantity;
	}
	@Override
	public String toString() {
		//output structure
		return "Product: [pid=" + pid + ", pname=" + pname + ", prise=" + prise + ", quantity=" + quantity + "]";
	}
	
	
}

public class Test1 {

	int pid;
	String pname;
	int prise;
	int quantity;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Product	pr[]=new Product[3];

		pr[0]=new Product(101,"bag",2000,1);

		pr[1]=new Product(102,"Mobile",20000,2);

		pr[2]=new Product(103,"Kurta",500,4);
		
		
		for(int i=0;i<pr.length;i++) {
			System.out.println(pr[i].toString());
		}
	}

}
