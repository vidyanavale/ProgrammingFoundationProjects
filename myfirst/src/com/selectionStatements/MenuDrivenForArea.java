package com.selectionStatements;

import java.util.Scanner;

public class MenuDrivenForArea {
	
	public static void main(String arg[]) {
		
		Scanner sc= new Scanner(System.in);
		
		System.out.println("MENU \n 1.Circle \n 2.Triangle \n 3.Rwctangle \n 4.Exit");
		System.out.println("Enter your Choice:");
		int choice =sc.nextInt();
		switch(choice)
		{
		case 1 :
			System.out.println("You Selected Circle");
			break;
		case 2 :System.out.println("You Selected Circle");
		break;
			
		case 3 :System.out.println("You Selected Circle");
		break;
		case 4 :System.exit(0);
		}
		
	}

}
