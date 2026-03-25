package com.linkcode.Wrapper;

public class Parsing {
	
	public static void main(String[] args) {
		//parsing  -String  ----pm
		String str="10";
		int a=Integer.parseInt(str);
		System.out.println(str+10);
		System.out.println(a+10);
		
		
		
		//3.String to double
		String st1="10.9";
		double d=Double.parseDouble(st1);
		System.out.println(st1+10);
		System.out.println(d+10);
		
		//4.String to float
		String st2="3.14";
		float f=Float.parseFloat(st2);
		System.out.println(st2+10);
		System.out.println(f+10);
		
		//5.String to byte
		String st3="25";
		byte b=Byte.parseByte(st3);
		System.out.println(st3+10);
		System.out.println(b+10);
		
		//6.String to long
		String st4="99807l";
		long l=Long.parseLong(st4);
		System.out.println(st4+10);
		System.out.println(l+10);
		
		
		
		
		
		
		
		
	}
	
	
}
