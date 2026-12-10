package com.dec2;

public class Test6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[]= {10,4,5,6,2,3};
		
		for(int i=0;i<a.length;i++) {
			System.out.print(a[i]+ " ");
		}
		System.out.println();
		System.out.println("Reverse Array:");
		
		for(int i=a.length-1;i>0;i--) {
			System.out.print(a[i]+" ");
		}
		System.out.println();
	}

}
