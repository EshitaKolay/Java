package com.dec2;

public class Test11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int v=0;
		int c=0;
		String str="JavaProgramming";

		//iterating over each charters of 
		for(int i=0;i<str.length();i++) {
			//i=0:"J" 
			//toLowercase(charAt(0)):j
			char ch=Character.toLowerCase(str.charAt(i));//Character in-bulid
			
			if(ch>='a' && ch<'z') {
				if(ch=='a' || ch=='e' ||ch=='i' ||ch=='o'|| ch=='u') {
					v++;
				}
				else {
					c++;
				}
			}
		}
		System.out.println("Count of vowels:"+v);
		System.out.println("Count of Consonents:"+c);

	}

}
