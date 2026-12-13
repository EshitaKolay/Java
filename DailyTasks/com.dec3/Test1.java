package com.dec3;

public class Test1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		StringBuilder st=new StringBuilder("Java");
		System.out.println(st);
		st.append("language");
		System.out.println(st);
		st.append("spring boot");
		System.out.println(st);
		
		System.out.println("String size:"+st.length());
		st.replace(2, 10, "spring AI");
		System.out.println(st);
	}

}
