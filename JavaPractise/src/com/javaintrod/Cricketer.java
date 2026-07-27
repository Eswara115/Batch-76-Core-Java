package com.javaintrod;

public class Cricketer {
   //static variables
	static int countryId;
	static String countryName;
	// instance variables
	int jerseyNo;
	String CricketerName;
	
	
	public static void main(String[] args) {
		System.out.println("Welcome to an  Cricket team Information");
		//System.out.println("jerseyNo: " );
		//System.out.println("jerseyName: ");
		// Initialization
		countryId=91;
		countryName="INDIA";
		//accessing
        System.out.println("countryID: " +countryId);
        System.out.println("countryName: " +countryName);
        
        countryId=69;
		countryName="AUSTRALIA";
        System.out.println("countryID: " +countryId);
        System.out.println("countryName: " +countryName);
        
        //System.out.println(jerseyNo);
        //System.out.println(jerseyName);
        
	}
	

}
