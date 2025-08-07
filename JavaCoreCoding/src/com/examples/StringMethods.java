package com.examples;

public class StringMethods {

	public static void main(String[] args) {
		String string = "I expect five hundred dollars ($500).";
		String string1 = "I expect five hundred dollars ($500).";
		System.out.println(string.charAt(5));
		System.out.println(string.codePointAt(5));
		System.out.println(string.codePointBefore(5));
		System.out.println(string.compareTo(string1));
		System.out.println(string.codePointCount(0, 10));
		System.out.println(string.concat(string1));
		System.out.println(string.contains(string1));
		System.out.println(string.contentEquals(string1));
		System.out.println(String.copyValueOf(string1.toCharArray()));
		System.out.println(string.endsWith("."));
		System.out.println(string.equals(string1));

	}

}
