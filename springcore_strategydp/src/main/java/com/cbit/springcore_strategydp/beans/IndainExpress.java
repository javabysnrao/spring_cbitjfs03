package com.cbit.springcore_strategydp.beans;

public class IndainExpress implements Courier{
	@Override
	public String processDelivery(String items) {
		return "Items "+items+" are delivered through IndainExpress";
	}
}
