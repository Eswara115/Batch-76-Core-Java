//Create a class Movie with the following Data 

//•movieName 
//•releasedYear 
//•ticketPrice

//And Create 3 objects for class and take different data to assign into the variables using each object reference and display the details 


package com.javaintrod;

public class Movies {
	String movieName;
    int releasedYear;
    double ticketPrice;
    
	public static void main(String[] args) {
		System.out.println("PAN INDIA TOLLYWOOD MOVIES LIST");
		System.out.println("-----MOVIE1 Info-----");
		Movies M1 = new Movies();
		M1.movieName="SALAAR";
		M1.releasedYear=2023;
		M1.ticketPrice=500.00;
		
		System.out.println("MovieName: " +M1.movieName);
		System.out.println("MovieName: " +M1.releasedYear);
		System.out.println("MovieName: " +M1.ticketPrice);
		
		System.out.println("-----MOVIE2 Info-----");
		Movies M2 = new Movies();
		M2.movieName="RRR";
		M2.releasedYear=2022;
		M2.ticketPrice=400.00;
		
		System.out.println("MovieName: " +M2.movieName);
		System.out.println("MovieName: " +M2.releasedYear);
		System.out.println("MovieName: " +M2.ticketPrice);
		
		System.out.println("-----MOVIE3 Info-----");
		Movies M3 = new Movies();
		M3.movieName="PUSHPA2";
		M3.releasedYear=2024;
		M3.ticketPrice=600.00;
		
		System.out.println("MovieName: " +M3.movieName);
		System.out.println("MovieName: " +M3.releasedYear);
		System.out.println("MovieName: " +M3.ticketPrice);

	}

}
