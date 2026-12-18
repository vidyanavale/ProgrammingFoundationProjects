//Accept number from user and print its table using while and for loop.

package com.loops;

import java.util.Scanner;

public class TableofNumbers {
	public static void main(String args[]) {
		
		Scanner sc= new Scanner(System.in);
		
		int number,i=1;
		System.out.println("Enter the Number:");
		number =sc.nextInt();
		System.out.println("Table of:"+number);
		while(i<=10) {
			System.out.println(number*i);
			i++;
		}
		System.out.println("Table of:"+number+" using For Loop is");
		for(i=1;i<=10;i++) {
			System.out.println(number*i);
		}
		sc.close();
	}

}
