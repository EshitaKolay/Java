package com.dec3;
import java.util.Scanner;

class StudentApp{
	int rno;
	String name;
	int m1,m2,m3;
	int per;
	
	StudentApp(int rno, String name, int m1, int m2, int m3){
		//when global variables and parameters variables are same we use this key word
		//so the complier doesn't get confused
		//It refers the current block
		//reference 
		//This is used for constructor only
		this.rno=rno;
		this.name=name;
		this.m1=m1;
		this.m2=m2;
		this.m3=m3;
		
		System.out.println("Name:"+name+"\nrollno:"+rno+"\nMarks:"+m1+" "+m2+" "+m3);
	}
	
	StudentApp(int m1,int m2,int m3){
		this.m1=m1;
		this.m2=m2;
		this.m3=m3;
		
		int total=m1+m2+m3;
		per=(total*100)/300;
		System.out.println("Total:"+total);
		System.out.println("Percentage:"+per);
	}
	void result() {
		System.out.print("Your Grade is:");
		if(per>=90) {
			System.out.println("O");
		}
		else if(per>=80) {
			System.out.println("A");
		}
		else if(per>=65) {
			System.out.println("C");
		}
		else if(per>=50) {
			System.out.println("D");
		}
		else {
			System.out.println("F");
		}
	}
}
public class Demo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StudentApp s1=new StudentApp(101,"abc",88,99,70);
		StudentApp s2=new StudentApp(88,99,70);
		s2.result();
	}

}
