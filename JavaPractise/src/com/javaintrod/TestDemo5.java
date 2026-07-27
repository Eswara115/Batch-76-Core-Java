package com.javaintrod;

public class TestDemo5 {
	
	
 static void addition() {
	 int a = 10 ; int b =20;
	 System.out.println("Addition: " +(a + b));
	 Substraction();
 }
 static void Substraction() {
	 int c = 100 ; int d = 50;
	 System.out.println("Substraction: "+(c-d));
	 TestDemo5 obj = new TestDemo5();
	 obj.Multiplication();
 }
 
void Multiplication() {
	int e = 5 ; int f = 2;
	 System.out.println("Mltiplication: "+(e * f));
	Divison();
}

void Divison() {
	int g = 50 ; int h = 3;
	System.out.println("Divison: " +(g / h));
}


	public static void main(String[] args) {
		addition();

	}
	
}
