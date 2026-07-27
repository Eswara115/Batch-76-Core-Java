package com.javaintrod;

public class Student {

	public static void main(String[] args) throws ClassNotFoundException {
		System.out.println("Welcome to Java World");
		System.out.println(Class.forName("com.javaintrod.HelloWorld"));
		System.out.println(Class.forName("java.lang.System"));
		System.out.println(Class.forName("java.lang.String"));
		System.out.println(Class.forName("com.mysql.cj.jdbc.Driver"));



	}

}
