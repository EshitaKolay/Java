package com.dec2;

public class Test13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="MAM";
		String rev="";
		for(int i=str.length()-1;i>=0;i--) {
			rev=rev+str.charAt(i);
		}
		//equals - buildin
		if(str.equals(rev)) {
			System.out.println("Is pallindrom");
		}
		else {
			System.out.println("not palindrom");
		}

	}

}
