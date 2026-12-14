package com.dec4;

class Food{
	private String foodname;
	private int price;
	public String getFoodname() {
		return foodname;
	}
	public void setFoodname(String foodname) {
		this.foodname = foodname;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	
}
public class Test5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Food f= new Food();
		f.setFoodname("Veg kadai");
		System.out.println(f.getFoodname());
		f.setPrice(200);
		System.out.println(f.getPrice());

	}

}
