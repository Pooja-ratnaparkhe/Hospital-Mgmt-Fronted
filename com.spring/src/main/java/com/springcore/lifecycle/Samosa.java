package com.springcore.lifecycle;

public class Samosa 
   {
	private double price;

	public Samosa() { // setter
		super();
		// TODO Auto-generated constructor stub
	}
	

	public double getPrice() { // getter
		return price;
	}

	public void setPrice(double price) {// default Constructor
		System.out.println("setting properyt");
		this.price = price;
	}
	

	@Override
	public String toString() { // toString()
		return "Samosa [price=" + price + "]";
	}
	

	public void init() {
		System.out.println("initialization method()");
	}
	
	
	public void destroy() {
		System.out.println("destroy method ");
	}

}
