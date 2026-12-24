package com.dec8;

import java.util.ArrayList;
import java.util.TreeSet;
//sorting without using collections.sort();
public class Test1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<Integer>a1=new ArrayList<Integer>();
		
		a1.add(2);
		a1.add(5);
		a1.add(3);
		System.out.println(a1);
		TreeSet<Integer>t1=new TreeSet<Integer>(a1);
		System.out.println(t1);

	}

}
