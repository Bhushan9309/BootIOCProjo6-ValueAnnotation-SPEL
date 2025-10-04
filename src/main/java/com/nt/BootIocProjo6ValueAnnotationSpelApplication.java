package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.sbeans.Hotel;

@SpringBootApplication
public class BootIocProjo6ValueAnnotationSpelApplication {

	public static void main(String[] args) 
	{
		//get IOC container
	ConfigurableApplicationContext ctx=	SpringApplication.run(BootIocProjo6ValueAnnotationSpelApplication.class, args);
          //get Hotel object reference
	Hotel hotel =ctx.getBean("hotel",Hotel.class);
	System.out.println(hotel);
	}//main

}//class
