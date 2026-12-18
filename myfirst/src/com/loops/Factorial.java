//Accept the number and calculate factorial of it.

package com.loops;

import java.util.Scanner;

public class Factorial {
	
public static void main(String args[]) {
	
	int i=1,fact=1,num;
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the number:");
	num=sc.nextInt();
	
	while(i<=num) {
		
		fact=fact*i;
		i++;
	}
	
	/*for(i=1;i<=num;i++)
	{
		fact=fact*i;	
	}*/
	System.out.println("Factorial of number is:" +fact);
	sc.close();
}
}
