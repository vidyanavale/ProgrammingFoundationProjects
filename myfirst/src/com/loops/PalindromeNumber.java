package com.loops;

import java.util.Scanner;

public class PalindromeNumber {

public static void main(String args[]) {
		
		int num,rem,reverse=0;
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the number:");
		num =sc.nextInt();
		int original = num;
		
		while(num!=0) {
			
			rem =num%10;
			num=num/10;
			reverse = (reverse*10)+rem;
		}
		if(reverse == original) {
			System.out.println("The "+reverse +" Is Palindrome Number");
		}
		else {
			System.out.println("The "+reverse +" Is  Not Palindrome Number");
		}
		
		sc.close();
	}

}
