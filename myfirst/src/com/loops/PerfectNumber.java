// Accept a number and check whether it is a perfect number or not (6-1+2+3=6)
//i.e sum of its divident =origininal number

package com.loops;

import java.util.Scanner;

public class PerfectNumber {
	
	public static void main(String args[]) {
		
		int num,sumOfDivident=0,i=1;
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the number:");
		num =sc.nextInt();
		
		while(i <= num/2) {
				
			if(num%i == 0)
			{
				sumOfDivident =sumOfDivident+i;
				}
			i++;	
			}
		if(num>1 && sumOfDivident ==num) {
			
			System.out.println("The "+sumOfDivident +" Is Perfect Number");
		}
		else {
			System.out.println("The number Is  Not a Perfect Number");
		}
		
		sc.close();
	}

}
