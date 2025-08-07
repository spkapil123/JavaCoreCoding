package com.examples;

import java.util.Scanner;
import java.util.zip.Deflater;

public class CompressApeString {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the compressed string : ");
		String data=sc.nextLine();
		char[] charArray=data.toCharArray();
		int count=1;
		String output="";
		for (int i = 0; i < charArray.length; i++) {
			char c = charArray[i];
			if(i == charArray.length-1) {
				output=output+c+count;
				break;
			}
			
			char c1 = charArray[i+1];
			if(c==c1) {
				count++;
			}else {
				output=output+c+count;
				count=1;
			}
			
		}
		System.out.println(output);
		
		
		
	}

}
