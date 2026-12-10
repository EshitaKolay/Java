package com.dec2;

public class Test10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String a="Hello";
		String x= new String("Hello ALL");
		
		System.out.println(a);
		System.out.println(x);
		
		System.out.println(x.toLowerCase());
		System.out.println(x.toUpperCase());
		System.out.println(x.length());
		
		String c= new String("Rainbow");
		
		//as we required index we therefore we will take length o the string
		for(int i=0;i<c.length();i++) {
			System.out.print(c.charAt(i)+" ");
			//charAt - Iterating over each character of the string
			//index start with 0
			//print the prints the character at current index 
		}

	}

}
