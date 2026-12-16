package com.dec7;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class Test7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		HashSet<String>language=new HashSet<String>();
		
		language.add("Java");
		language.add("Groovy");
		language.add("Scala");
		language.add("Python");
		language.add("C");
		language.add("Asp.Net");
		
		System.out.println(language);
		
		LinkedHashSet<String>language1=new LinkedHashSet<String>();
		
		language1.add("Java");
		language1.add("Groovy");
		language1.add("Scala");
		language1.add("Python");
		language1.add("C");
		language1.add("Asp.Net");
		
		System.out.println(language1);
		

		TreeSet<String>language2=new TreeSet<String>();
		
		language2.add("Java");
		language2.add("Groovy");
		language2.add("Scala");
		language2.add("Python");
		language2.add("C");
		language2.add("Asp.Net");
		
		System.out.println(language2);
		
	}

}
