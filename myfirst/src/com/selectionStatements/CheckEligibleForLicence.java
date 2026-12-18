// Accept the age from user and display appropriate message for issuing licence :
// less than 18 years Display :"No Licence"
// above 18 years Dispaly :"Issue Licence"

package com.selectionStatements;

import java.util.Scanner;

public class CheckEligibleForLicence {
	
	public static void main(String arg[]) {
		
		int age;	
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the age:");
		age= sc.nextInt();
		
		if(age>=18) {
			System.out.println("Issue Licence");
		}else {
			System.out.println("No Licence");
		}
		
		
	sc.close();
		
		
	}

}
