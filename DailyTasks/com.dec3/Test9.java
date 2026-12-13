package com.dec3;
class AnimalInformation{
	void sound(){
		System.out.println("Animal Sound...");
	}
}
class DogApp extends AnimalInformation{
	void sound() {
		System.out.println("Bow Bow...");
	}
}
class CatApp extends AnimalInformation {
	void sound() {
		System.out.println("Meow Meow....");
	}
}
public class Test9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DogApp d1=new DogApp();
		d1.sound();
		CatApp c=new CatApp();
		c.sound();
	}

}
