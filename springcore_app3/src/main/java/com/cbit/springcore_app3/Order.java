package com.cbit.springcore_app3;

public class Order {

	private int orderId;
	private String itemName;
	private int itemQty;
	private double itemPrice;
	private ShippingAddress shippingAddress;
	
	public void setShippingAddress(ShippingAddress shippingAddress) {
		this.shippingAddress = shippingAddress;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	public void setItemQty(int itemQty) {
		this.itemQty = itemQty;
	}
	public void setItemPrice(double itemPrice) {
		this.itemPrice = itemPrice;
	}
	
	public void displayOrderDetails() {
		System.out.println(orderId+"  "+itemName+"   "+itemQty+"  "+itemPrice);
		shippingAddress.displayShippingAddress();
	}
}
