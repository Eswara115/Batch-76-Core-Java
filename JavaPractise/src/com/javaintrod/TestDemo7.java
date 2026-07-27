package com.javaintrod;

public class TestDemo7 {
	static int n=0;
    //static int n=1;
    {
    n++;
    	// n--;
    	
    	
    }
	public static void main(String[] args) {
		TestDemo7 d = new TestDemo7();
		TestDemo7 d1 = new TestDemo7();
		TestDemo7 d2 = new TestDemo7();
		TestDemo7 d3 = new TestDemo7();
		TestDemo7 d4 = new TestDemo7();
		TestDemo7 d5 = new TestDemo7();
		System.out.println("count: "+n);
     //TestDemo7 d1 = new TestDemo7();
     
     
	}

}
// find the count of object created insert a class 2 objects. Expected output is count:2