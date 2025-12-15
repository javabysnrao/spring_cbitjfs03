package com.cbit.springcore_app2;

import java.util.Map;
import java.util.Set;

public class Student {

	private int id;
	private String name;
	private Set<String> subjects;
	private Map<String,Integer> marks;
	
	public Student(int id, String name, Set<String> subjects, Map<String, Integer> marks) {
		super();
		this.id = id;
		this.name = name;
		this.subjects = subjects;
		this.marks = marks;
	}
	public void setId(int id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setSubjects(Set<String> subjects) {
		this.subjects = subjects;
	}
	public void setMarks(Map<String, Integer> marks) {
		this.marks = marks;
	}
	public void displayStudentInfo() {
	  System.out.println(id+"  "+name+"  "+subjects);
	  System.out.println("Marks List :"+marks);
	}
}
