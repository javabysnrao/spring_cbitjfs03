package com.cbit.springcore_strategydp.beans;

public class BlueDart implements Courier{
	@Override
	public String processDelivery(String items) {
		return "Items "+items+" are delivered through BlueDart";
	}
}
