package com.javaintrod;


public class TestDemo8 {
	@Override
	protected void finalize() throws Throwable {
		System.out.println("Finalize method");
	}
	public static void main(String[] args) {
		TestDemo8 C = new TestDemo8();
		System.out.println(C);
		TestDemo8 C1 = new TestDemo8();
		System.out.println(C1);
		TestDemo8 C2 = new TestDemo8();
		System.out.println(C2);
		TestDemo8 C3 = new TestDemo8();
		System.out.println(C3);
		
		C1=null;
		C2=null;
		System.gc();

	}

}
