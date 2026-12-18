//Accept Distance in meters and convert it into centimeters (1m=100cm)

package com.basic_programs;

import java.util.Scanner;

public class Distance {
	
	public static void main(String args[]) {
		
		Scanner sc =new Scanner(System.in);
		float distanceInMeters,Distance;
		
		System.out.println("Enter the Distance in Meters:");
		distanceInMeters =sc.nextFloat();
		
		Distance =distanceInMeters*100;
		System.out.println("Distance in Centimeters is:"+Distance);
		sc.close();
		
	}

}
