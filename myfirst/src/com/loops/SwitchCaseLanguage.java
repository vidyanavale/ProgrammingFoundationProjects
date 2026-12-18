package com.loops;

import java.util.Scanner;

public class SwitchCaseLanguage {

	public static void main(String args[]) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("MENU \n 1.English \n 2.Hindi \n 3.Marathi \n 4.Exit");
		System.out.println("Enter your Choice:");
		int choice =sc.nextInt();
		switch(choice)
		{
		case 1 :
			System.out.println("You Selected English");
			break;
		case 2 :
			System.out.println("You Selected Hindi");
			break;
		case 3 :
			System.out.println("You Selected Marathi");
			break;
		case 4 :
			System.exit(0);
			
			default: System.out.println("Invalid Choice.");
			break;
	}
		sc.close();
	}
}
