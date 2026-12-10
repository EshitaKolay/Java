package com.dec2;

public class Test14 {

	//find out occurrence of character
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="programming";
		
		for(int i=0;i<str.length();i++) { //for original string
			int count=0;//character occurrences
			
			//dummy variable to know that particular character was visited or not
			boolean visited=false;
			
			//visited or not
			for(int j=0;j<i;j++) { //for dummy string
				if(str.charAt(i)==str.charAt(j)) {
					visited=true;// if visited then change to true
					break;
				}
			}
			
			if(visited) 
				continue;
			//equality
			for(int x=0;x<str.length();x++) {
				if(str.charAt(x)==str.charAt(i)) {
					count++;
				}
			}
			System.out.println(str.charAt(i)+" "+"Charecter count:"+count);
		}
		
	}

}
