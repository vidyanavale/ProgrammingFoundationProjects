package com.methods;

import java.util.Scanner;

public class methodSquare {
	
	public static int squareofNumber(int num) {
	
			return num*num;	
	}
	 public static void main(String args[]) {
			
			Scanner sc =new Scanner(System.in);
			
			System.out.println("Enter the number:");
			int num =sc.nextInt();
			
			int result =squareofNumber(num);
			
			System.out.println("Square of a:"+num+" is:"+result);
		    sc.close();
		   }

}
