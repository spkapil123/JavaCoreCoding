package com.examples;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Regex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Pattern pattern = Pattern.compile("w3school", Pattern.CASE_INSENSITIVE);
		Matcher match = pattern.matcher("W3school i like!");
		boolean y=match.find();
		System.out.println(y);

	}

}
