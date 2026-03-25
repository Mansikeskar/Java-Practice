package com.linkcode.Wrapper;

public class Boxing {
	
	public static void main(String[] args) {
		
		//Non-Primitive to primitive
		//I integer
		
		Integer i=10;
		int i1=i.intValue();
		int c=i;
		System.out.println(10+i1);
		System.out.println(c);
		
		//2.char
		Character ch='a';
		char ch1=ch.charValue();
		char ch2=ch;
		System.out.println(ch1+10);
		System.out.println(ch2);
		
		//3.double
		Double d=99.9;
		double d1=d.doubleValue();
		double d2=d;
		System.out.println(d1+10);
		System.out.println(d2);
		
		//4.Float
		Float f=3.14f;
		float f1=f.floatValue();
		float f2=f;
		System.out.println(f1+10);
		System.out.println(f2);
		
		//Byte
		Byte b=25;
		byte b1=b.byteValue();
		byte b2=b;
		System.out.println(b1+10);
		System.out.println(b2);
		
		//6.Long
		Long l=99223l;
		long l1=l.longValue();
		long l2=l;
		System.out.println(l1+10);
		System.out.println(l2);
		
		//7.Boolean
		Boolean a=true;
		boolean a1=a.booleanValue();
		boolean a2=a;
		System.out.println(a1);
		System.out.println(a2);
		
		//8.short
		Short s=10;
		short s1=s.shortValue();
		short s2=s;
		System.out.println(s1+10);
		System.out.println(s2);
		
		
		
		
		
		
		
		
	}

}
