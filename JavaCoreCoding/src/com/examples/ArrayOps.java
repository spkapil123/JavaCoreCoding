package com.examples;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ArrayOps {
	
	public static List<Integer> performOperations(List<Integer> arr, List<List<Integer>> operations){
		List<Integer> intArr=new ArrayList<Integer>();
		intArr.addAll(arr);
		for (List<Integer> op : operations) {
			Integer lowerBound=op.get(0);
			Integer upperBound=op.get(1);
			List<Integer> leftPart=new ArrayList<Integer>();
			List<Integer> centerPart=new ArrayList<Integer>();
			List<Integer> rightPart=new ArrayList<Integer>();
			leftPart.addAll(intArr.subList(0, lowerBound));
			centerPart.addAll(intArr.subList( lowerBound,upperBound));
			rightPart.addAll(intArr.subList( upperBound,intArr.size()));
			
			//Collections.reverse(centerPart);
			
			leftPart.addAll(centerPart.reversed());
			leftPart.addAll(rightPart);
			intArr=leftPart;
			
		}
		return intArr;
	}

	public static void main(String[] args) {
		List<Integer> arr=Arrays.asList(3,2,3,7,9,8,6);
		List<List<Integer>> ops=Arrays.asList(Arrays.asList(2,4),Arrays.asList(3,6));
		List<Integer> finalString=ArrayOps.performOperations(arr,ops); 
		System.out.println( "Result Array is ");finalString.forEach((x) -> System.out.println(x));// output : 
			//3273986
		//3278936

	}

}
