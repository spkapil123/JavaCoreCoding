package com.examples;

import java.util.Arrays;
import java.util.stream.Stream;

public class FibanocciStream {

	public static void main(String[] args) {
		Stream.iterate(new int[] {1,1}, x -> new int[]{x[1],x[0]+x[1]}).limit(10).flatMapToInt(x -> Arrays.stream(x)).forEachOrdered(System.out::print);;

	}

}
