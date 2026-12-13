package com.dec3;
class Student{
	 int rno;
	 String sname;
	/*int rno=21;
	String name="Sam";*/
	 void disp(int rno,String sname) {
		 System.out.println(rno+" "+sname);
	 }
	 
}

public class Test2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  
		Student s= new Student();
		//System.out.println(s.rno+""+s.name);
	     s.disp(1,"A");
	     s.disp(2, "B");
	     s.disp(3, "C");
		
	}

}
