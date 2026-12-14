package com.dec4;

import java.util.Scanner;

class Vehicle{
	Scanner sc=new Scanner(System.in);
	String vehicleNumber;
	String ownerName;
	String vehicleType;
	Vehicle() {
		System.out.println("Enter Vehicle Name:");
		vehicleNumber=sc.next();
		System.out.println("Enter Owner Name:");
		ownerName=sc.next();
		System.out.println("Enter Vehicle Type");
		vehicleType =sc.next();
	}
}

class ParkingDetail extends Vehicle{
	int parkingHours;
	int ratePerHour;
	int amt=0;
	int dis=0;
	ParkingDetail() {
		System.out.println("Enter Parking Hours:");
		parkingHours=sc.nextInt();
		System.out.println("\n-----Parking Receipt----");
		System.out.println("Vehicle Name:"+vehicleNumber);
		System.out.println("Owner Name:"+ownerName);
		System.out.println("Vehicle Type"+vehicleType);
		System.out.println("Parking Hours:"+parkingHours);
		System.out.println("Rate Per Hour:50");
		if(parkingHours>5) {
			dis=((parkingHours*50)*10)/100;
			amt=(parkingHours*50)-dis;
		}
		else {
			amt=(parkingHours*50)/100;
		}
		System.out.println("Discount:"+dis);
		System.out.println("Final Amount:"+amt);
	}
}

public class Demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ParkingDetail c=new ParkingDetail();
	}

}
