//Accept a character from user and check it is digit or any other character.
//(Use ASCI value from 48 to 57 it indicates 0 to 9)

package com.selectionStatements;

import java.util.Scanner;

public class CheckForDigit {
	
	public static void main(String args[]) {
		
		char ch;
		
		Scanner sc =new Scanner(System.in);	
		
		System.out.println("Enter the Character:");
		ch=sc.next().charAt(0);
		if(ch>=48 && ch<=57) {
			
			System.out.println("IT is digit");
		}
		else {
			System.out.println("some other character");
		}
		sc.close();
	}

}
