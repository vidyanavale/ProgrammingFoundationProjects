//Print Armstrong numbers between 1 to 500;

package com.loops;

import java.util.Scanner;

public class RangeOfArmsstrongNumbers {
	
	public static void main(String args[]) {
		
		int last,first;
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the number first number:");
		first =sc.nextInt();
		System.out.println("Enter the number last number :");
		last =sc.nextInt();
			
		for(int i=first;i<=last;i++) {
			
			int num =i;
			int sum =0;
			int remainder =0;
			
			while(num>0) {
				remainder = num%10;
				sum =sum+(remainder*remainder*remainder);
				num=num/10;
			}
			if(sum == i) {
				System.out.println(i);
			}
			
			
			
			
			
		}
		sc.close();
	}
	

}
