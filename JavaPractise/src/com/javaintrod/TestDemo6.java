package com.javaintrod;

public class TestDemo6 {
	static {
		//System.out.println("Called1");
		TestDemo6 d = new TestDemo6();
		d.display();
	}
	
	
    void display() {
    	System.out.println("abc");
    	display1();
    }
    
    void display1() {
    	
    	System.out.println("def");
        display2();
    	
    }
    void display2() {
    	
    	System.out.println("ghi");
        display3();

    }
    void display3() {
    	
    	System.out.println("lmn");

    }
	public static void main(String[] args) {
  

	}

}
