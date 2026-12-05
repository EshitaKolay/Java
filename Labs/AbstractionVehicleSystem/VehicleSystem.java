package com.dec5;
abstract class Vehicle{
	abstract void start();
}
class Car extends Vehicle{
	void start() {
		System.out.println("This is class car");
	}
}
class Bike extends Vehicle{
	void start() {
		System.out.println("This is class bike");
	}
	
}
public class VehicleSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car c=new Car();
		c.start();
		Bike b=new Bike();
		b.start();
	}

}
