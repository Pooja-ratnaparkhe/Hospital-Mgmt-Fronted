package com.springcore.ref;

public class B {
	
	private int y;
	

	public int getY() 
	{
		return y;
	}

	public void setY(int y)
	{
		this.y = y;
	}
	

	public B()  //constructor
	{
		super();
		// TODO Auto-generated constructor stub
	}
	

	@Override   //toString()
	public String toString() 
	{
		return "B [y=" + y + "]";
	}

}
