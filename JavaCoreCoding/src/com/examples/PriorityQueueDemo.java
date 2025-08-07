package com.examples;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.PriorityQueue;

public class PriorityQueueDemo {

	public static void main(String[] args) {
		PriorityQueue<String> priorityQueue=new PriorityQueue(Collections.reverseOrder());
		priorityQueue.add("Kamal");
		priorityQueue.add("Kapil");
		priorityQueue.add("Tushara");
		priorityQueue.add("Kiran");
		
		//priorityQueue.forEach(System.out::println);
		
		do{
			System.out.println(priorityQueue.poll());
		}while(!priorityQueue.isEmpty()) ;
		
		Deque<String> deque=new ArrayDeque<String>();
		
		deque.addLast("Hockey");
		deque.add("Cricket");
		deque.addFirst("Football");
		Iterator<String> deI=deque.iterator();
		while(deI.hasNext()) {
			System.out.println(deI.next());
		}
		
		
		
		

	}

}
