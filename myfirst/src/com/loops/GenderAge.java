/*Accept the Gender and Age from the user(in the from of character 'm' and 'f')
 * if age is greater than 25 and gender is 'f' ---> eligible for ploicy 1
 * if age is greater than 25 and gender is 'm' ---> eligible for ploicy 2
 * others eligible for policy 3
 * 
 * */

package com.loops;

import java.util.Scanner;

public class GenderAge {

	public static void main(String args[]) {
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the Age:");
		int age =sc.nextInt();
		
		System.out.println("Enter the Gender (m/f):");
		char gender =sc.next().charAt(0);
		
		if(age >= 25 && gender =='f' ) {
			System.out.println("Eligible for policy 1");
		}
		else if (age >= 25 && gender =='m' ){
			System.out.println("Eligible for policy 2");
		}
		else {
			System.out.println("Eligible for policy 3");
		}
		
		sc.close();
		
	}
	
	
}
