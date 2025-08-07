package com.examples;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Stream;

public class SoryArrInt {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter the Arry :");
		String[] arr = sc.nextLine().split(",");
		Integer[] intArr = new Integer[arr.length];
		for (int i = 0; i <  arr.length; i++) {
			intArr[i] = Integer.parseInt(arr[i]) ;
		}
//		
//		List<Integer> intList=Arrays.asList(intArr);
//		Collections.sort(intList);
//		System.out.println(intList);
		
		Arrays.sort(intArr);
		System.out.println(Stream.of(intArr).iterator().toString());

	}

}
