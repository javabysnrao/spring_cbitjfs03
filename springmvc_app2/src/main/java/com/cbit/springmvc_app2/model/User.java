package com.cbit.springmvc_app2.model;

public class User {

	private String name;
	private String email;
	private String contact;
	private String address;
	public User(String name, String email, String contact, String address) {
		super();
		this.name = name;
		this.email = email;
		this.contact = contact;
		this.address = address;
	}
	public String getName() {
		return name;
	}
	public String getEmail() {
		return email;
	}
	public String getContact() {
		return contact;
	}
	public String getAddress() {
		return address;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public void setContact(String contact) {
		this.contact = contact;
	}
	public void setAddress(String address) {
		this.address = address;
	}
}
