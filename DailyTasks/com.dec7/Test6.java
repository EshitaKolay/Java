package com.dec7;

import java.util.Vector;

public class Test6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Vector<String>fruits=new Vector<String>();
		
		fruits.add("apple");
		fruits.add("banana");
		fruits.add("Pyanapple");
		System.out.println(fruits);
		
		System.out.println("Use loop");
		for(String f:fruits) {
			System.out.println(f);
		}
		fruits.add(1,"Cherry");
		System.out.println(fruits);

		fruits.set(2, "mango");
		System.out.println(fruits);
	
	}

}
