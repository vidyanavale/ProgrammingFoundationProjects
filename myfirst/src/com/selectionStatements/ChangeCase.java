//write a program to convert user entered character to its opposite case.
//(Hint :use ASCI value a-z 97-122 and A-Z is 65-90)

package com.selectionStatements;

import java.util.Scanner;

public class ChangeCase {
	public static void main(String arg[]) {
		
		char ch;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Character:");
		ch=sc.next().charAt(0);
		
		
		if(ch>=97 && ch<=122) {
			
			ch = (char)(ch-32);
			System.out.println("Uppecase:" +ch);
		}
		else if(ch>=65 && ch<=90) {
			ch=(char)(ch+32);
			System.out.println("Lowercase:"+ch);
		}
		else {
			System.out.println("not an alphbet");
		}
		
		sc.close();
		
	}

}
