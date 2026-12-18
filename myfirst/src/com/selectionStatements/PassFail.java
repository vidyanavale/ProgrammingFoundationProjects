// Accept the percentage if it is less than 35 it is fail otherwise pass.

package com.selectionStatements;

import java.util.Scanner;

public class PassFail {

	public static void main(String args[]) {
		
		float percentage;
		
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter the percentage:");
		percentage=sc.nextFloat();
		
		if(percentage>35) {
			System.out.println("PASS");
		}
		else {
			System.out.println("FAIL");
		}
		sc.close();
		
	}
}
