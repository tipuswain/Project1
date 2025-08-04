package com.jvmtest;

import java.lang.reflect.Method;

public class Student {

	public String getName() {
		return "Tipu";
	}

	public int getSal() {
		return 10;
	}

	public static void main(String[] args) throws ClassNotFoundException {
		Class c = Class.forName("com.jvmtest.Student");
		int count = 0;
		Method[] m1 = c.getDeclaredMethods();
		for (Method m : m1) {
			count++;
			System.out.println(m);
		}
		System.out.println(count);
		Student s1=new Student();
	     Student s2=new Student();
	     System.out.println(s1==s2);
	     Class c1=s1.getClass();
	     Class c2=s2.getClass();
	     System.out.println(c1==c2);
	}
     
}
