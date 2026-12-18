/*Accept a year from user and check whether it is leap year or not (leap year is divisible by 4 )
if the leap year is divisible by 400 it is a leap year OR
 if year is divisible by 4 but not by 100 it is a leap year
(Hint Logical && and || )*/
package com.selectionStatements;

import java.util.Scanner;

public class LeapYear {
	public static void main(String arg[]) {
		
		int year;
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the year:");
		year =sc.nextInt();
		
		if((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)){
			
			System.out.println(year+":It is leap year");
		}
		else {
			System.out.println(year+":year is not leap year");
		}
		sc.close();
	}

}
