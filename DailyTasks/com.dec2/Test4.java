package com.dec2;

public class Test4 {

	//Largest and smallest element
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {34,19,10,2,3};
		//storing values in different variables
		int max = a[0]; //34
		int min = a[0]; //34
		
		for(int i=0;i<a.length;i++) {
			if(a[i]>max) {
				max=a[i]; //change in the max value not in array
			}
			if(a[i]<min) {
				min=a[i]; //change in min value not in array
			}
		}
		System.out.println("minimum elemnet:"+min);
		System.out.println("Maximun elemnet:"+max);
	}

}
