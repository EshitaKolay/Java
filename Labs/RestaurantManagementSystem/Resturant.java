package com.dec3;

import java.util.Scanner;

public class Resturant {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int ch=0;
		int foodId;
		int price=0;
		int total=0;
		int discount;
		int finalBill;
		
		int count=0;
		int foodIds[]=new int[10];//collecting the ids of food
		 boolean orderPlaced=false;
		
		do {
			System.out.println("========= RESTAURANT MANAGEMENT SYSTEM =========");
			System.out.println("1. Display Food Menu");
			System.out.println("2. Place Food Order");
			System.out.println("3. Calculate Total Bill");
			System.out.println("4. Apply Discount");
			System.out.println("5. Cancel Order");
			System.out.println("6. Exit");
			System.out.println("Enter Your Choice:");
			ch=sc.nextInt();
			
			switch(ch) {
			
			//display menu
			case 1: {
			System.out.println("Id Menu:");
			System.out.println("1. Pizza          ...Rs.250");
			System.out.println("2. Burger      ...Rs.150");
			System.out.println("3. Sandwich         ...Rs.80");
			System.out.println("4. Pasta         ...Rs.200");
			System.out.println("5. CFrench Frices      ...Rs.70\n");
			};
			break;
			case 2: {
				System.out.println("Enter Food Id (0 to stop ordering):");
				do {
					System.out.println("Food ID:");
					foodId=sc.nextInt();
					price=0;
					switch(foodId) {
					case 1: price=250;
					break;
					case 2: price=150;
					break;
					case 3: price=80;
					break;
					case 4: price=200;
					break;
					case 5: price=70;
					break;
					case 0: 
						break;
					default: System.out.println("Invalid food Id!");
					}
					if(price>0) {
						if(count<foodIds.length) {
							foodIds[count]=foodId;
							count++;
							total+=price;
							orderPlaced=true;
							System.out.println("food added to order!");
						}
						else {
							System.out.println("Order limit reached!");
							foodId=0;
						}
					}
				}while(foodId!=0);
			}
			break;
			
			case 3:{
				if(orderPlaced) {
					System.out.println("Total Bill: Rs."+total);
				}
				else {
					System.out.println("Please place an order first!");
				}
				}
			break;
			case 4:{
				if(orderPlaced) {
					if(total>500) {
						discount=total*10/100;
						finalBill=total-discount;
						System.out.println("Discount: Rs."+discount);
						System.out.println("Final bill after discount:"+finalBill);
					}
					else {
						System.out.println("No discount available!");
						System.out.println("Minimum bill should be Rs.500 to get discount");
					}
					
				}
				else {
					System.out.println("Please Place an order First!");
				}
			}
			break;
			case 5: {
				count=0;
				total=0;
				orderPlaced=false;
				System.out.println("Order canclled!");
			}
			break;
			//exiting 
			case 6:System.out.println("Thanks for visiting!");;
			break;
			default:System.out.println("Wrong choice!\n");
			break;
			}
		}
		while(ch!=6);
	}

}
