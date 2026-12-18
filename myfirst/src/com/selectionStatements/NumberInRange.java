// Accept a number from user and find whether it is in range of 100 to 200 or not

package com.selectionStatements;

import java.util.Scanner;

public class NumberInRange {
	public static void main(String args[]) {
		
		int number;
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter the number:");
		number =sc.nextInt();
		
		if(number>= 100 && number<= 200) {
			System.out.println("Number is In Range of 100 to 200:"+number );
		}
		else {
			System.out.println("Number is not in range of 100- 200:"+number);
		}
		sc.close();
	}

}
