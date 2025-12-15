package com.cbit.springcore_lifecycle_annotations;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
	public static void main(String[] args) {

		AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
		DisplayMessage dm = ctx.getBean("displayMessage", DisplayMessage.class);
		dm.displyWishMessage("Raja");
	}
}
