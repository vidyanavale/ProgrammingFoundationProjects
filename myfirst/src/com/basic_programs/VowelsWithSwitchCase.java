//Accept a character from user and and check if it is a vowel or other character.(Use Switch case)


package com.basic_programs;

import java.util.Scanner;

public class VowelsWithSwitchCase {
	public static void main(String args[]) {
		
		Scanner sc =new Scanner(System.in);
		char ch;
		int choice;
		do {
		System.out.println("Enter your choice:");
		System.out.println("Menu:\n 1.a \n 2.e \n 3.i \n 4.o \n 5.u \n");
		ch=sc.next().charAt(0);
		choice =sc.nextInt();
	
	
		switch(ch) {
		case 1 :
			System.out.println(" its is vowel");
		break;
		case 2:
			System.out.println(" its is vowel");
		break;
		case 3:
			System.out.println(" its is vowel");
		break;
		case 4:
			System.out.println(" its is vowel");
			break;
		case 5:
			System.out.println(" its is vowel");
			break;
		case 6:
			System.exit(0);	

		default:System.out.println("Some other character.");
		
		}
		}while(choice !=6);
		
		sc.close();
	}

}
