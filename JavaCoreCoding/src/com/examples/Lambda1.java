package com.examples;

import java.io.*;
import java.util.*;


interface PerformOperation {
 boolean check(int a);
}


class MyMath {
 
	public static boolean checker(PerformOperation p, int num) {
		return p.check(num);
	}

	public PerformOperation isOdd() {
	
		return a -> a%2 != 0;
	
	}

	public PerformOperation isPrime(){ 
	
		return a -> {
			int b=a/2;
			if(a==0||a==1)return false;
			for(int i=2; i< b ; i++){
				if(a%i==0){
					return false;
				}
			}
			return true;
		};

	}

	PerformOperation isPalindrome() {
	
		return  (a) -> {
			String num = Integer.toString(a);
			String rev ="";
			for( int i=0;i < num.length();i++){
				rev= num.charAt(i)+rev;
			}
			if(num.equals(rev))return true;
			else return false;
		};

	}


}

public class Lambda1 {

	public static void main(String[] args) throws IOException {
		  MyMath ob = new MyMath();
		  BufferedReader br = new BufferedReader(new InputStreamReader(System.in)); 
		  System.out.println("Enter a number greater than 1 : ");
		  int T = Integer.parseInt(br.readLine());
		  PerformOperation op;
		  boolean ret = false;
		  String ans = null;
		  while (T--> 0) {
		   System.out.println("Enter 1 to check even or odd followed by space, then provide the number to check for even or odd. \n OR \n"
				   		+ "Enter 2 to check prime or composite followed by space, then provide the number to check for prime or composite. \n OR \n"
						   + "Enter 3 to check whether a number is Palindrome or not,  followed by space, then provide the number to check if Palindrome or not. \n");
		   String s = br.readLine().trim();
		   StringTokenizer st = new StringTokenizer(s);
		   int ch = Integer.parseInt(st.nextToken());
		   int num = Integer.parseInt(st.nextToken());
		   if (ch == 1) {
		    op = ob.isOdd();
		    ret = ob.checker(op, num);
		    ans = (ret) ? "ODD" : "EVEN";
		   } else if (ch == 2) {
		    op = ob.isPrime();
		    ret = ob.checker(op, num);
		    ans = (ret) ? "PRIME" : "COMPOSITE";
		   } else if (ch == 3) {
		    op = ob.isPalindrome();
		    ret = ob.checker(op, num);
		    ans = (ret) ? "PALINDROME" : "NOT PALINDROME";

		   }
		   System.out.println(ans);
		  }
		 }

}
