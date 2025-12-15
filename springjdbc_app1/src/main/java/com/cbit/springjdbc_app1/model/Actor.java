package com.cbit.springjdbc_app1.model;

public class Actor {

	private int id;
	private String name;
	private String role;
	private double renumeration;
	private String address;
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String getRole() {
		return role;
	}
	public double getRenumeration() {
		return renumeration;
	}
	public String getAddress() {
		return address;
	}
	public void setId(int id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public void setRenumeration(double renumeration) {
		this.renumeration = renumeration;
	}
	public void setAddress(String address) {
		this.address = address;
	}
}
