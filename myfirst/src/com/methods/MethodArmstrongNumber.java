/*Write a function to check whether the three digit number is an Armstrong Number .
 * if it is print the message " It is An Armstrong number" else print that " it is not An Armstrong number "
 * Accept the number from user in main();  
 * 
 * 
 * */package com.methods;

import java.util.Scanner;

public class MethodArmstrongNumber {
	
	public static void checkArmstrongNumber(int num) {
		int sum =0;
		int rem =0;
		int original =num;
		
		while(num!=0) {
			
			rem =num%10;
			num=num/10;
			sum=sum+(rem*rem*rem);
		}
		if(original == sum) {
			System.out.println("The Number Is Armstrong Number");
		}
		else {
			System.out.println("The Number Is Not Armstrong Number");
		}
		
		
	}
	public static void main(String args[]) {
		
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Ente the Three Digit Number:");
		int num =sc.nextInt();
		
		 checkArmstrongNumber(num);
		
		sc.close();
		
		
	}
}
