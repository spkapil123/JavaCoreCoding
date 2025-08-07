package com.test;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegularExpressions {

	public static void main(String[] args) {
		Pattern p=Pattern.compile("(Kapil123)(a23)",Pattern.CASE_INSENSITIVE );
		System.out.println(p.pattern());
		Matcher m=p.matcher("kapil123a23tKapil123a23Kapil123a23");
		System.out.println(m.groupCount());
		System.out.println(m.find());
		Boolean b= Pattern.matches(".*123$", "l123");
		System.out.println(b);
		System.out.println(Pattern.quote("Kapil"));
		String[] a=p.split("AKapil1234Kapil1234",0);
		System.out.println(a[0]+a[1]+a[2]+a[3]);

	}

}
