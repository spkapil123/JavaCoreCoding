package com.examples;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.function.Predicate;

public class LinkedListTest {

	public static void main(String[] args) {
		LinkedList<String> lList = new LinkedList<String>();
		lList.add("Apple");
		lList.add("Banana");
		lList.add("Orange");
		//Predicate<String> fruitTest= x -> x.equals("Banana");
		lList.removeIf(x -> x.equals("Banana"));
		//lList.forEach(System.out::println);
		Iterator iteraor=lList.iterator();
		while(iteraor.hasNext()) {
			String next=iteraor.next().toString();
			
			
			System.out.println(next);
		}
		
		ListIterator<String> literator = lList.listIterator();
		while(literator.hasNext()) {
			literator.next();
			
			literator.set("Guava");
//			String next=literator.next().toString();
//			System.out.println(next);
		}
		literator.previous();
		literator.previous();
		literator.forEachRemaining(System.out::println);
		
		
		

	}

}
