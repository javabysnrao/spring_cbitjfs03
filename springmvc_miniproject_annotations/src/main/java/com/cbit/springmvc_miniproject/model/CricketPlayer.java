package com.cbit.springmvc_miniproject.model;

public class CricketPlayer {

	private Integer id;
	private String name;
	private Integer age;
	private String role;
	private Integer matches;
	private Integer score;
	private String address;
	public Integer getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public Integer getAge() {
		return age;
	}
	public String getRole() {
		return role;
	}
	public Integer getMatches() {
		return matches;
	}
	public Integer getScore() {
		return score;
	}
	public String getAddress() {
		return address;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setAge(Integer age) {
		this.age = age;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public void setMatches(Integer matches) {
		this.matches = matches;
	}
	public void setScore(Integer score) {
		this.score = score;
	}
	public void setAddress(String address) {
		this.address = address;
	}
}
