package com.cbit.springcore_annotations.beans;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope(value = "singleton")
public class Employee {

	@Value("${eid}")
	private int id;
	@Value("${ename}")
	private String name;
	@Value("${esalary}")
	private String salary;
	
	@Autowired
	private Date date;
	
	public void displayEmployee() {
		System.out.println(id+" "+name+"  "+salary);
		System.out.println(date);
	}
}
