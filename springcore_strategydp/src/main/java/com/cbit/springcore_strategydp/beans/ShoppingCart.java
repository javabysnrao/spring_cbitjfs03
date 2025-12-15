package com.cbit.springcore_strategydp.beans;

import java.util.Arrays;

public class ShoppingCart {
	
	private Courier courier;
	
	public void setCourier(Courier courier) {
		this.courier = courier;
	}

    
	public String doShopping(String items[],double amounts[]) {
		String itemsList = Arrays.toString(items);
		double totalAmount = 0.0;
		for(double ta : amounts) {
			totalAmount = totalAmount+ta;
		}
		
		String message = courier.processDelivery(itemsList);
		return "Shopping Completed and Total Amount "+totalAmount+" Delivery :"+message;
	}
}
