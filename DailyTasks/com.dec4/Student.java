package com.dec4;
class Deatials{
	int rollNo;
	String Name;
	int marks;
	public Deatials(int rollNo, String Name, int marks) {
		super();
		this.rollNo = rollNo;
		this.Name = Name;
		this.marks = marks;
	}
	@Override
	public String toString() {
		return "Deatials [rollNo=" + rollNo + ", Name=" + Name + ", marks=" + marks + "]";
	}
	
	
}
public class Student {

	int rollNo;
	String Name;
	int marks;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Deatials st[]=new Deatials[3];
		
		st[0]= new Deatials(1,"ABC",90);
		st[1]= new Deatials(2,"XYZ",80);
		st[2]= new Deatials(3,"PQR",70);
		
		for(int i=0;i<st.length;i++) {
			System.out.println(st[i]);
		}
	}

}
