package com.dec2;

public class Test9 {

	//Jagged array
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//two dimensional array
		//creating array with specifying the size of row
		int a[][]=new int[3][];
		
		//Assigning column size for each row
		a[0]=new int[2]; //enter the size not the index 
		a[1]=new int[3];
		a[2]=new int[4];
		
		a[0][0]=1;
		a[0][1]=2;
		
		a[1][0]=3;
		a[1][1]=4;
		a[1][2]=5;
		
		a[2][0]=6;
		a[2][1]=7;
		a[2][2]=8;
		a[2][3]=9;
		
		for(int i=0;i<a.length;i++) { 
			//since each rows column is of different size 
			//we will take length of each row
			for(int j=0;j<a[i].length;j++) {
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
			}
		
	}

}
