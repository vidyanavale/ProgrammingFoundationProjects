package com.methods;

import java.util.Scanner;

	public class methodSwapWithVariables {
			
	 static void swappingofNumbers(int a,int b) {
			int temp;
			 temp = a;
			 a=b;
			 b=temp;
		 System.out.println("REsult is \n"+ " a:"+a+" b:" +b);
			}
			 static void swappofNumbersWithoutVariable(int a,int b) {
			
				 a=a+b; //12+10 =22 a=22
				 b=a-b; //22-10 =12 b=12
				 a=a-b; //22-12 =10 a=10
			 System.out.println("REsult is \n"+ " a:"+a+" b:" +b);
		}
	 public static void main(String args[]) {
			
			Scanner sc =new Scanner(System.in);
			
			System.out.println("Enter the first number:");
			int a =sc.nextInt();
			
			System.out.println("Enter the second number:");
			int b =sc.nextInt();
			
			swappofNumbersWithoutVariable(a,b);
			//swappingofNumbers(a,b);
			
			//System.out.println("Square of a:"+num+" is:"+result);
		    sc.close();
		   }

}
