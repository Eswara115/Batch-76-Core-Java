package com.javaintrod;

public class TestDemo1 {

	// public static void main(String[] args) {
		// Static data
		static int a = 10;
		
		static  {
			System.out.println("Static block 1 called");
		}
		
		static  {
			System.out.println("Static block 2 called");
		}
		public static void main(String[] args) {

		System.out.println("Main method started: " +a);
		
		}
		// static is invalid token after main method execution
		static  {
		System.out.println("Static block 3 called");
		}
	}


