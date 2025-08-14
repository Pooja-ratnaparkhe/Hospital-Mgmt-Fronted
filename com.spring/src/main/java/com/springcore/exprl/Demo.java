package com.springcore.exprl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Demo {
	
	@Value("#{22+11}")
	private int x;
	
	@Value("#{20+10}")
	private int y;
	
	@Value("#{8-6>3}")
	private boolean isActive;
	
	@Value("#{1.2+3.5}")
	private double a;

	public int getX() {
		return x;
	}
	public void setX(int x) {
		this.x = x;
	}
	public int getY() {
		return y;
	}
	public void setY(int y) {
		this.y = y;
	}
	
	
	@Override
	public String toString() { //toString () is variable declare
		return "Demo [x=" + x + ", y=" + y + ", isActive=" + isActive + ", a=" + a + "]";
	}
	
	
		
	}


