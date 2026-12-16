package com.dec7;

import java.util.ArrayList;
import java.util.Iterator;

public class Test3 {

	public static void main(String[] args) {
		ArrayList<String>names=new ArrayList<String>(); 
		//<>- Generic type <ReturnTypeOfObject>
		//names - object or list
		
		//add() -  store data
		//at a time stores only one element
		names.add("vandana");
		names.add("raj");
		names.add("madhuri");
		names.add("jhon");
		names.add("sam");
		
		//iterate data - to read the data
		//size() - to check the list length
		for(int i=0;i<names.size();i++) {
			System.out.println(names.get(i)); //to read only object data
		}

		//enhance for loop - forEach
		//for(returntype variableName: object)
		//objects returntype
		//it doesn't work with array as it requires object to work
		System.out.println("using Foreach loop:");
			for(String x:names) {
				System.out.println(x);
		}
				
		System.out.println("Using Iterator Interface:");
		//Iterator class- collect and read(traverse) data
		//iterator interface is use to read in sequence
		Iterator<String>itr=names.iterator();
		
		//hasNext() - boolean operation
		//next(); - works like ++ operator
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		

	}

}
