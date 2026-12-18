 //Accept the time Duration in minutes convert it into seconds.
  
package com.basic_programs;

import java.util.Scanner;

public class TimeConversion {

	public static void main(String args[]) {
		
		int time;
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter the time in Minutes:");
		time =sc.nextInt();
		
		float result=time*60;

		System.out.println("Time in Seconds:"+result);
		
		sc.close();
		
	}
}
