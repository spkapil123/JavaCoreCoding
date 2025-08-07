package com.examples;

import java.util.Scanner;

public class HCF2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first number: ");
		int n1=sc.nextInt();
		System.out.println("Enter second number: ");
		int n2=sc.nextInt();
		
		while(n1!=n2) {
			if(n1>n2) {
				n1=n1-n2;
			}else {
				n2=n2-n1;
			}
			
		}
		
		System.out.println("HCF is : "+n2);
		

	}

}
