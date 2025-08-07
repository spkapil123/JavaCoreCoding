package com.examples;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamTest {

	public static void main(String[] args) throws IOException {
		List<String> stringList=Arrays.asList("India", "UnitedKingdom", "UnitedStates","Australia", "Canada");
		Stream<String> stringStream1=stringList.stream();
		stringStream1.forEachOrdered(System.out::println);
		
		System.out.println("///////////////////////////////////////////////////////////////");
		
		String[] stringArr = {"India", "UnitedKingdom", "UnitedStates","Australia", "Canada"};
		Stream<String> stringStream2=Arrays.stream(stringArr);
		stringStream2.forEachOrdered(System.out::println);
						
		System.out.println("///////////////////////////////////////////////////////////////");
		
		Stream<String> stringStream3=Stream.of("India","UnitedKingdom","UnitedStates","Australia", "Canada");
		stringStream3.forEachOrdered(System.out::println);
		
		System.out.println("///////////////////////////////////////////////////////////////");
			
		Stream<String> stringStream4=Files.lines(Paths.get("C:\\Users\\spkap\\OneDrive\\Desktop\\MyJobSearch\\2025\\StreamCountries.txt"));
		stringStream4.forEachOrdered(System.out::println);
		
		System.out.println("///////////////////////////////////////////////////////////////");
		
		String streamString="UnitedKingdom";
		IntStream stringStream5=streamString.chars();
		stringStream5.forEachOrdered(System.out::println);
		
		System.out.println("///////////////////////////////////////////////////////////////");
		
		Stream<Object> stringStream6=Stream.builder().add("India").add("UnitedKingdom").add("Australia").build();
		
		System.out.println("///////////////////////////////////////////////////////////////");
		
		//Stream<Integer> intStream=Stream.iterate(-1, n -> n*2 );
		//intStream.forEachOrdered(System.out::println);
		
		System.out.println("///////////////////////////////////////////////////////////////");
		Stream<Integer> intStream=Stream.generate(() -> 2 );
		intStream.forEachOrdered(System.out::println);
		
	}

}
