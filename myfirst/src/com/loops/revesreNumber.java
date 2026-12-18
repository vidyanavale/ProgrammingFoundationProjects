//Accept the number from user and reverse the entered the number

package com.loops;

import java.util.Scanner;

public class revesreNumber {

	public static void main(String args[]) {
		
		int num,rem,rev=0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number:");
		num=sc.nextInt();
		
		while(num!=0) {
			
			rem =num%10;
			num =num/10;
			rev=(rev*10)+rem;
		}
		System.out.println("Reverse of number is:"+rev);
		sc.close();
	}
}
