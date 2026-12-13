package com.dec3;
class AnimalInfo{
	void sound() {
		System.out.println("Animal Sound...");
	}
}
class Dog extends AnimalInfo{
	void eat() {
		System.out.println("Dog is eating");
	}
}

class Cat extends Dog{
	void bark() {
		System.out.println("Cat is barking");
	}
}


public class Test7 {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Cat c=new Cat();
		c.sound();
		c.eat();
		c.bark();

	}

}
