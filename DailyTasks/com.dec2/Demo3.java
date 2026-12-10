package com.dec2;

public class Demo3 {

	//discard repeated elements
	public static void main(String[] args) {
		//Original array
		int arr[]= {23,44,23,55,66,44};
		//store non duplicated values
		int temp[]=new int[arr.length];//length same as original array

		int count=0;
		
		for(int i=0;i<arr.length;i++) {
			
			boolean isDuplicate=false;//if the number occur again or not
			
			for(int j=0;j<count;j++) { //looping within the arr
				if(arr[i]==temp[j]) { //if same
					isDuplicate=true; //convert the duplication as true for the current loop
					break;//break the current loop
				}
			}
			
			if(isDuplicate==false) {//if not same
				temp[count]=arr[i];//add it to temp
				count++; //increase the count
			}
		}
				
		//print the array
		for(int i=0;i<count;i++) {
			System.out.print(temp[i]+" ");
		}
	}

}
