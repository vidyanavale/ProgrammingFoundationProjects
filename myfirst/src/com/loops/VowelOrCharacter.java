// Accept a character from user and check if it is a vowel 
//or other character(use switch case) 


package com.loops;

import java.util.Scanner;

public class VowelOrCharacter {

	public static void main(String args[]) {
	
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the character.");
		char ch = sc.next().charAt(0);
		
		switch(ch) {
		
		case 'a':
		case 'e':
		case 'i':
		case 'o':
		case 'u':
		case 'A':
		case 'E':
		case 'I':
		case 'O':
		case 'U':
			System.out.println("It is vowel");
			break;
		default :System.out.println("It is not vowel.");
		}
		sc.close();
		}
}