package com.javaintrod;

public class TestDemo3 {
    static void test() {
    	System.out.println("Called 1 method");
    	test1();
    }
    static void test1() {
    	System.out.println("Called 2 method");
    	test2();
    }
    	
    static void test2() {
    	System.out.println("Called 3 method");
    }
	public static void main(String[] args) {
		System.out.println("Main method started");
		System.out.println("Main method ended");
		test();
		

	}

}
