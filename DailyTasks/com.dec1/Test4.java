package com.dec1;

import java.util.Scanner;
//Ternary operator
public class Test4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Number:");
		int no= sc.nextInt();
		String result=(no>0)? "Positive" :"Negative";
		
		System.out.println("Entered number is: "+result);
		
		int i=10;
		System.out.println("Value for i:"+i);
		
		int j=i;
		j+=1; //j=j+1
		System.out.println("value for j is:"+j);//11
		
		int k=j;
		
		k*=10; //k=k*10
		System.out.println("value for k is:"+k);//110
		
		int l=k;
		
		l/=2;
		System.out.println("Value for l is:"+l);
				
	}

}
