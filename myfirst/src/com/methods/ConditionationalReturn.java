package com.methods;

import java.util.Scanner;

public class ConditionationalReturn {
	
	public static int checkNum(int num) {
			
			int rem,sum=0;
			int original=num;
			while(num!=0) {
				
				rem= num%10;
				num=num/10;
				sum= sum+rem*rem*rem;
			}
			if(original== sum)
			{
				return 1;
			}
			else {
				return 0;
			}	
		}
		public static void main(String args[]) {	
			
			Scanner sc =new Scanner(System.in);
			
			System.out.println("Enter the number");
			
			int num =sc.nextInt();
			int result=checkNum(num);
			System.out.println("Result is:"+result);
			sc.close();
			
		}
}
