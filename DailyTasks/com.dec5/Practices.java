package com.dec5;
class InvalidAgeException extends Exception{

	public InvalidAgeException(String msg) {
		super(msg);
	}
	
}
public class Practices {
	int age=15;
	void checkAge() throws InvalidAgeException{
		if(age<18) {
			throw new InvalidAgeException("Not Eligible to vote");
		}
		else {
			throw new InvalidAgeException("Eligible to vote");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Practices a=new Practices();
		try {
			a.checkAge();
		}
		catch(InvalidAgeException e) {
			//System.out.println(e);
			e.printStackTrace();
		}
		
	}

}
