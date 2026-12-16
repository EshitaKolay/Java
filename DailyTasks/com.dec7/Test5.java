package com.dec7;

import java.util.LinkedList;

public class Test5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<Integer>L1=new LinkedList<Integer>();
		
		L1.add(100);//adding data into Linked list
		L1.add(200);
		L1.add(100);
		L1.add(300);
		System.out.println(L1);
		L1.addFirst(1000);
		L1.addLast(2000);
		
		L1.add(1,5000);
		System.out.println(L1);
		
		L1.remove();//by default 1st element is removed
		System.out.println(L1);
		
		L1.remove(2);
		System.out.println(L1);

		L1.removeFirstOccurrence(100);
		System.out.println(L1);
		
		L1.removeLastOccurrence(100);
		System.out.println(L1);
	}

}
