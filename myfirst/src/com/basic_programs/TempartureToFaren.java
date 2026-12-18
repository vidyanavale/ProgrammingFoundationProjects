// Accept the Temperature in to Celsious and convert it in to Fahrenheit.(Fahrenheit= celsious*9/5+32);

package com.basic_programs;

import java.util.Scanner;

public class TempartureToFaren {

	
	public static void main(String args[]) {
		
		float temp,Fahrenheit;
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the Temperature:");
		temp= sc.nextFloat();
		
		Fahrenheit=(temp*9/5)+32;
		System.out.println("Temperature in Fahrenheit is:"+Fahrenheit);
		
		sc.close();
		
		
	}
}
