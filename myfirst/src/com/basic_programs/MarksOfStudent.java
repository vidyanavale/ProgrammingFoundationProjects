//Accept marks of 3 subject and display its Total and Average

package com.basic_programs;

import java.util.Scanner;

public class MarksOfStudent {
	public static void main(String args[]) {
		
		int sub1,sub2,sub3;
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Marks of Three subject:");
	//	System.out.println("Enter the Marks of sub2:");
	//	System.out.println("Enter the Marks of sub3:");
		sub1 = sc.nextInt();
		sub2 =sc.nextInt();
		sub3 =sc.nextInt();
		int TotalMarks = sub1+sub2+sub3;
		float Avg= TotalMarks/3;
		System.out.println("Total Marks:"+TotalMarks+ "\nAverage Marks" +Avg);
		
		
		
		sc.close();
	}

}
