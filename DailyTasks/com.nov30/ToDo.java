package com.nov30;

import java.util.Scanner;

public class ToDo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your id");
		int taskId =sc.nextInt();
		System.out.println("Enter your task name:");
		String taskName = sc.next();
		System.out.println("Enter start date");
		String startdata = sc.next();
		System.out.println("Enter end date:");
		String enddate = sc.next();
		System.out.println("Enter the status:");
		Boolean status = sc.nextBoolean();
		System.out.println("Details:"+"\nID:"+taskId+
				"\nTask Name:"+taskName+
				"\nStart Date:"+startdata+
				"\nEnd Date:"+enddate+
				"\nStatus:"+status);
	}

}
