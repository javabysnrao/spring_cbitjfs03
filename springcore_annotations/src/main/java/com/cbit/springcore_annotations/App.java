package com.cbit.springcore_annotations;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.cbit.springcore_annotations.beans.Employee;

public class App {
    public static void main(String[] args) {
        
    	     AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
    	     Employee e = ctx.getBean("employee", Employee.class);
    	     e.displayEmployee();
    }
}
