/*Calculate the power of number accept the power and number from the user.
 * and should be passed to the function.Result should be printed in main().
 * */

package com.methods;

import java.util.Scanner;

public class MethodOfPower {
	
	 static int CalculatePower(int num,int exponent) {
		
		int power =1;
		int i=1;
		
		while(i<=exponent) {
			
			power =power*num;
			i++;
		}
		return power;	
	}
	public static void  main(String args[]) {
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the base number :");
		int num =sc.nextInt();
		System.out.println("Enter the exponent :");
		int exponent =sc.nextInt();
		
		int result =CalculatePower(num,exponent);
		System.out.println("result is ="+result);
		
		sc.close();
	}

}
