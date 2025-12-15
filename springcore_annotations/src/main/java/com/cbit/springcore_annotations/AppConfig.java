package com.cbit.springcore_annotations;

import java.util.Date;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;

@Configuration
@ComponentScan(basePackages = "com.cbit.springcore_annotations.*")
@PropertySource("classpath:/employee.properties")
public class AppConfig {
	
	@Bean
	@Scope(value = "singleton")
	public Date date() {
		return new Date();
	}

}
