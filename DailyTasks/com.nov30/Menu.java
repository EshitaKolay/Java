package com.nov30;

public class Menu {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int menuId=101;
		String menuname="Pasta";
		int quantity=2;
		int price=30;

		System.out.println("Menu Id:"+menuId+"\nMenu Name:"+menuname+
				"\n qunatity:"+quantity+"\n price:"+price);
		System.out.println("Total Bill:"+(quantity*price));
	}

}
