package com.dec7;

import java.util.ArrayList;
import java.util.Collections;

/*
 * 1.store 5 student name
 * 2.search particular name variable in list or not
 * 3.update one name
 * 4.delete on name
 * 5.Sort name alphabetically/
 */
public class Test2 {

	private static final String Iterator = null;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//interface to store manage retrieve delete data
		//framework in java
		//extended from itterable interfaces
		//group of object therefore we use warper class to create object
		
		//List interface
		ArrayList<String>names=new ArrayList<String>(); 
		//<>- Generic type <ReturnTypeOfObject>
		//names - object or list
		
		//add() -  store data
		names.add("vandana");
		names.add("raj");
		names.add("madhuri");
		names.add("jhon");
		names.add("sam");
		
		System.out.println(names);
		
		//Search data
		//.contains() - boolean
		if(names.contains("ajay")) {
			//indexOf() - returns the index of data
			System.out.println("Name is availble"+"at index:"+names.indexOf("raj"));
		}
		else {
			System.out.println("Search data is not available!");
		}
		
		//.set(int index, E element) -update data
		names.set(2, "madhuri patil");
		System.out.println(names);
		
		//Collections.sort() - sort data in alphabetical order
		Collections.sort(names);
		System.out.println(names);
		
		//.remove() - deletes data
		names.remove(3);
		System.out.println(names);
		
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
		
		
		
		
	}

}
