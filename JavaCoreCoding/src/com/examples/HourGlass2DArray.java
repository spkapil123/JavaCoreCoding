package com.examples;

import java.util.*;
import java.io.*;
import java.util.stream.*;

public class HourGlass2DArray {
	
	class Result {

	    /*
	     * Complete the 'hourglassSum' function below.
	     *
	     * The function is expected to return an INTEGER.
	     * The function accepts 2D_INTEGER_ARRAY arr as parameter.
	     */

	    public static int hourglassSum(List<List<Integer>> arr) {
	        PriorityQueue<Integer> heap=new PriorityQueue<>(Collections.reverseOrder());
	        
//	        int j=2, i=3;
//	        System.out.println(arr.get(i).get(j)+" "+
//	                arr.get(i+1).get(j)+" "+
//	                arr.get(i+2).get(j)+" "+
//	                arr.get(i+1).get(j+1)+" "+
//	                arr.get(i).get(j+2)+" "+
//	                arr.get(i+1).get(j+2)+" "+
//	                arr.get(i+2).get(j+2));
	        
	        for( int i=0; i<=3 ;i++){
	            for( int j=0;j<=3;j++){
	                heap.add(arr.get(i).get(j)+
	                arr.get(i).get(j+1)+
	                arr.get(i).get(j+2)+
	                arr.get(i+1).get(j+1)+
	                arr.get(i+2).get(j)+
	                arr.get(i+2).get(j+1)+
	                arr.get(i+2).get(j+2)
	                
	                );
	            }
	        }
	        heap.stream().forEachOrdered(System.out::println);
//	        for (Iterator iterator = heap.iterator(); iterator.hasNext();) {
//	        	System.out.println(heap.poll());
//				
//			}
	        
	        
			/* heap.stream().map(n -> n+"_").forEachOrdered(System.out::print); */
	        return heap.peek();
	    }

	}


	public static void main(String[] args) throws IOException {

        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        //BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        List<List<Integer>> arr = new ArrayList<>();

        IntStream.range(0, 6).forEach(i -> {
            try {
                arr.add(
                    Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                        .map(Integer::parseInt)
                        .collect(Collectors.toList())
                );
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        int result = Result.hourglassSum(arr);
        System.out.println(result);
        //bufferedWriter.write(String.valueOf(result));
        //bufferedWriter.newLine();

        bufferedReader.close();
        //bufferedWriter.close();

	}

}
