package com.javaintrod;

public class Cricketers {
    String cricketerName;
    int jerseyNo;
    byte age;
    
    static String countryName;
    static String boardName;
	public static void main(String[] args) {
		//int a = 10;
		Cricketers msd = new Cricketers();
		 countryName="INDIA";
		 boardName="IPL";
		 //System.out.println(a);
		System.out.println("countryName: ");
		System.out.println("boardname: ");
		msd.cricketerName= "mahendra Singh Dhoni";
		msd.jerseyNo= 7;
		msd.age=50;
		System.out.println("cricketer Name: " +msd.cricketerName);
		System.out.println("jerseyNo: " +msd.jerseyNo);
		System.out.println("age: " +msd.age);
		
        Cricketers vk = new Cricketers();
        countryName="INDIA";
		 boardName="ODI";
		System.out.println(Cricketers.countryName);
		System.out.println(Cricketers.boardName);
		vk.cricketerName= "Virat Kohli";
		vk.jerseyNo= 45;
		vk.age=49;
		System.out.println(vk.cricketerName);
		System.out.println(vk.jerseyNo);
		System.out.println(vk.age);
		
		
		
	}

}
