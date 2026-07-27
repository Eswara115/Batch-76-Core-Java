package com.javaintrod;

public class TestDemo4 {
 static void m1() {
	 System.out.println("m1 called");
	 m2();
 }
 static void m2() {
	 System.out.println("m2 called");
	 TestDemo4 obj = new TestDemo4();
	 obj.m3();
 }
 
void m3() {
	System.out.println("m3 called");
	m4();
}

void m4() {
	System.out.println("m4 called");
}


	public static void main(String[] args) {
		
m1();

	}
	public void Multiplication() {
		// TODO Auto-generated method stub
		
	}
	

}
