package com.dec2;

public class Test3 {
	//sum of all array elements
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//one dimensional array
		int arr[]= {10,20,30,4,5,6};
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum+=arr[i];
		}

		System.out.println("Sum is: "+sum);
	}

}
