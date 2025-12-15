package com.cbit.springcore_app3;

public class ShippingAddress {

	private String doorNo;
	private String city;
	private String state;
	private int pincode;
	public void setDoorNo(String doorNo) {
		this.doorNo = doorNo;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public void setState(String state) {
		this.state = state;
	}
	public void setPincode(int pincode) {
		this.pincode = pincode;
	}
	public void displayShippingAddress() {
		System.out.println(doorNo+"  "+city+"  "+state+"  "+pincode);
	}
	
}
