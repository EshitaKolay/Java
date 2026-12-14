package com.dec4;

class Animal{
	void sound() {
		System.out.println("Animal Sound");
	}
}
class Dog extends Animal{
	void sound() {
		super.sound();
		System.out.println("Bow Bow");
	}
}
class Cat extends Animal{
	void sound() {
		super.sound();
		System.out.println("Mewo Mewo");
	}
}
public class Test4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal a1,a2;
		a1=new Dog();
		a1.sound();
		
		a2=new Cat();
		a2.sound();
	}

}
