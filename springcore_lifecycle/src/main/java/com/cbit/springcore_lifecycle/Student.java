package com.cbit.springcore_lifecycle;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Student implements InitializingBean,DisposableBean{

	private int id;
	private String name;
	private String address;

	public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public void displayStudent() {
		System.out.println(id + "  " + name + "   " + address);
	}

	@Override
	public void afterPropertiesSet() throws Exception {
		System.out.println("Initialization logics executed");
	}

	@Override
	public void destroy() throws Exception {
		System.out.println("Cleaning logics executed");
	}

}
