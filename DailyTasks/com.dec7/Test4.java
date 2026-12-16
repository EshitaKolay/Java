package com.dec7;

import java.util.ArrayList;

public class Test4 {

	public static void main(String[] args) {
		ArrayList<String>names=new ArrayList<String>(); 
		names.add("Ajay");
		names.add("Vijay");
		System.out.println(names);
		
		ArrayList<String>uname=new ArrayList<String>();
		uname.add("Jiya");
		uname.add("sujay");
		uname.add("sakshi");
		//addAll() - adding multiple data together
		names.addAll(uname);
		//.clear() - delete whole data
		names.clear();
	}

}
