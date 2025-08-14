package com.springcore.auto.wire.annotation;

import org.springframework.beans.factory.annotation.Qualifier;

public class Address {
	
	private String street;
	private String city;
	
	
	@Override
	
	public String toString() {
		return "Address [street=" + street + ", city=" + city + "]";
	}
	

	public String getStreet() {
		return street;
	}
	
	public void setStreet(String street) {
		this.street = street;
		//System.out.println("inside Constructor");
		
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	
	

}
