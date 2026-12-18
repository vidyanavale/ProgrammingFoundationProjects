package com.basic_programs;

import java.util.Scanner;

public class KilogramsToGrams {

	public static void main(String args[]) {
		
		float num;
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the Weight in Kilograms:");
		
		num =sc.nextFloat();
		float Weightingrams= num*1000;
		
		System.out.println("Weight in Grams:" +Weightingrams+"gm");
		
		sc.close();
		
	}
}
