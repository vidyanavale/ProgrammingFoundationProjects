// Accept the character from the user and check whether it is vowel or not

package com.selectionStatements;

import java.util.Scanner;

public class CheckOvwelOrNot {
	public static void main(String args[]) {
		
		char ch;
		
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the Character:");
		ch = sc.next().charAt(0);
		
		if(ch=='a' || ch=='e' ||ch =='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' ||ch =='I' || ch=='O' || ch=='U') {
			System.out.println("it is vowel.");
		}
		else {
			System.out.println("Some other Character.");
		}
			sc.close();
	}

}
