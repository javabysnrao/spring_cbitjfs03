package com.cbit.springcore_lifecycle_annotations;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class DisplayMessage {

	@PostConstruct
	public void startUp() {
		System.out.println("Initialization Logics executed");
	}
	
	@PreDestroy
	public void cleanUp() {
		System.out.println("Cleaning Logics executed");
	}
	
	public void displyWishMessage(String name) {
		
		LocalDateTime ldt = LocalDateTime.now();
		int hour = ldt.getHour();
		if(hour <= 12) {
		 System.out.println("Mr/Miss "+name+ "Good Morning");
		}else if(hour > 12 && hour <=16 ) {
			 System.out.println("Mr/Miss "+name+ "Good Afternoon");
		}else if(hour > 16 && hour <=20) {
			 System.out.println("Mr/Miss "+name+ "Good Evening");
		}else {
			 System.out.println("Mr/Miss "+name+ "Good Night");
		}
	}
}
