package com.dec5;
//extending inbuilt exception class
class Number1 extends Exception{
	//Constructor for auto call
	Number1(String msg){
		super(msg);
	}
}
//Number1 is the custom exception name
//we are creating this using the exception in built class
//We define our own exception class and message, while Java provides the exception-handling mechanism.

public class Test7 {
	int i=-8;
	
	void show() throws Number1  { //throws declare the exception & written with method
		if(i<0) {
			//thorw the exception
			throw new Number1("Number is negative");
		}
		else {
			System.out.println("value is:"+i);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Test7 t=new Test7();
		
			
				try {
					// in try block we will call the method
					t.show();
				} catch (Number1 e) { //catch (eceptionName exceptionObject)
					// TODO Auto-generated catch block
					e.printStackTrace();
					//Prints the error message and the exact line where it happened.
				}
		
		
	}

}
