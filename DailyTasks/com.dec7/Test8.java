package com.dec7;

import java.util.HashMap;
import java.util.TreeMap;

public class Test8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashMap<Integer,String>emp= new HashMap<>();
		
		emp.put(101, "sam");
		emp.put(102, null);
		emp.put(102, "chicki");
		emp.put(103, "turturi");
		emp.put(101, "jiya");
		emp.put(104, "vandana");
		emp.put(105, null);
		System.out.println(emp);
		

		TreeMap<Integer,String>emp1= new TreeMap<>();
		
		emp1.put(12, "sam");
		emp1.put(3, null);
		emp1.put(2, "chicki");
		emp1.put(1, "turturi");
		emp1.put(12, "jiya");
		emp1.put(13, "vandana");
		emp1.put(15, null);
		System.out.println(emp1);
	}

}
