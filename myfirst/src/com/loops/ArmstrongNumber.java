
//Accept the number from user and check whether it Armstrong number or not.

package com.loops;

import java.util.Scanner;

public class ArmstrongNumber {
	
	public static void main(String args[]) {
		
		int num,rem,sum=0;
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter The Number:");
		num =sc.nextInt();
		int original = num;
		
		while(num!=0) {
			
			rem =num%10;
			num=num/10;
			sum = sum +rem*rem*rem;
		}
		if(sum ==original) {
			System.out.println("The "+sum +" Is Armstrong Number");
		}
		else {
			System.out.println("The "+sum +" Is  Not Armstrong Number");
		}
		
		sc.close();
	}

}
