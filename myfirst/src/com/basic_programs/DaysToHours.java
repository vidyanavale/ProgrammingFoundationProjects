
// Accept number of days and convert it into hours,Minutes,Seconds.
package com.basic_programs;

import java.util.Scanner;

public class DaysToHours {

	public static void main(String args[]) {
		
		Scanner scanner =new Scanner(System.in);
		
		int Days,resultInHours,resultInMinutes,resultInSeconds;
		
		System.out.println("Enter number of Days:");
		Days = scanner.nextInt();
		
		resultInHours =Days*24;
		resultInMinutes =24*60;
		resultInSeconds =24*60*60;
		System.out.println(+Days+" Days in Hours is:"+resultInHours+"Hr");

		System.out.println(+Days+" Days in Minutes is:"+resultInMinutes+"Minutes");

		System.out.println(+Days+" Days in Minutes is:"+resultInSeconds+"Seconds");
		scanner.close();
	
	}
}
