package com.examples;

import java.util.Vector;

public class VectorDemo {

	public static void main(String[] args) {
		Vector<String> vector = new Vector();
		System.out.println(vector.capacity());
		vector.add("Kapil");
		vector.add("Kamal");
		vector.add("Kiran");
		vector.add("Tushara");
		System.out.println(vector.parallelStream().anyMatch(x -> x.matches("K.*l$")));
		vector.forEach(System.out::println);
		

	}

}
