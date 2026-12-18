//check whether the accepted character is an alphabet Display the message accordingly 
//in main function. (hint :return 1 or 0)

package com.methods;

import java.util.Scanner;

public class MethodCheckAphabets {

	public static char checkCharAlphabet(char ch) {
		 if((ch >= 'A' && ch <'Z') || (ch >= 'a' && ch <='z')) {
			 
			 System.out.println("Character is Alphabet");
		 }
		 else {

			 System.out.println("Some other charcter");
		 }
		 return ch;
	 }
	
	   public static void main(String args[]) {
			
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the character:");
		char ch =sc.next().charAt(0);
		
		char result =checkCharAlphabet(ch);
		
		System.out.println("Entered Letter Or Number is:"+result);
	    sc.close();
	   }
}
