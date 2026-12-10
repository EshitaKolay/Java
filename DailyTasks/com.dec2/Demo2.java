package com.dec2;

public class Demo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {34,44,29,11,90};
		int fln=arr[0];
		int sln=arr[1];
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>fln) {
				sln=fln;
				fln=arr[i];
			}
		}
		
		System.out.println("First Largest number is:"+fln);
		System.out.println("Second largest number is:"+sln);

	}

}
