package com.examples;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.Scanner;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//System.out.println("Hello World!!");
		
		LocalDate date = LocalDate.now();
		System.out.println(date);
		
		 ArrayList<String> cars = new ArrayList<String>();
		    cars.add("Volvo");
		    cars.add("BMW");
		    cars.add("Ford");
		    cars.add("Mazda");
		    Collections.sort(cars);  // Sort cars
		    
		    for (String i : cars) {
		      System.out.println(i);
		    }
		 
		    //assertion example
		 int x=10;
		 //assert x>10 : "Overweight";
		 System.out.println("value is " + x);
		 
		 LocalDate localDate = LocalDate.now();
		 LocalTime localTime = LocalTime.now();
		 LocalDateTime localDateTime=LocalDateTime.now();
		 System.out.println(localDate);
		 System.out.println(localTime);
		 System.out.println(localDateTime);
		 DateTimeFormatter dateTimeFormatter= DateTimeFormatter.ofPattern("E, MMM dd yyyy", Locale.ENGLISH);
		 
		 System.out.println(localDateTime.format(dateTimeFormatter));
		 
		 
	}

}
