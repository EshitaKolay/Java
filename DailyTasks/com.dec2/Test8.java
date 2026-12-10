package com.dec2;

import java.util.Scanner;

public class Test8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of rows:");
		int row=sc.nextInt();
		System.out.println("Enter number of col:");
		int col=sc.nextInt();
		
		int a[][]= new int[row][col];
		System.out.println("Enter Elements");
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				a[i][j]=sc.nextInt();
			}
		}
		
		System.out.println("Elements entered:");
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}
		
		/*int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum+=arr[i];
		}
		 * */
		int sum=0;
		System.out.print("addition of elements:");
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				sum+=a[i][j];
			}
			}
		System.out.println(sum);
	}

}
