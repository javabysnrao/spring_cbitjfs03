package com.cbit.springcore_strategydp;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cbit.springcore_strategydp.beans.ShoppingCart;

public class App {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");
		ShoppingCart sc = ctx.getBean("sc", ShoppingCart.class);
		String items[] = {"Laptop","Mobile"};
		double amounts[] = {50000,15000};
		String result = sc.doShopping(items, amounts);
		System.out.println(result);
	}
}
