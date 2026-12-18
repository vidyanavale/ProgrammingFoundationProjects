package com.loops;

import java.util.Scanner;

public class sumofDigits {

	public static void main(String args[]) {
	
	int num,sum=0,rem;
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the number:");
	num=sc.nextInt();
	
	while(num!=0) {
		
		rem =num%10;
		num =num/10;
	   sum=sum+rem;
	}
	System.out.println("Sum of its digits is:"+sum);
	sc.close();
}
}
