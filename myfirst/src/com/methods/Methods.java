package com.methods;


	
public class Methods {
	
	private static void displayHello() {
		System.out.println("My  First Java Method");
		
	}
	static void add() { //no parameters no return value.
			int a=4,b=4;
			System.out.println(a+b);
		}
	static void add(int a,int b) {
		System.out.println(a+b); //with parameters and no return value.
	}
	static int addAB() { //no parameter but returns a value.
		int a=10,b=20;
		return a+b;
	}
	static int addAB(int a, int b) {    // with parameter and return value
		return a+b;
	}
	public static void main(String args[]) {
		displayHello();	
		add();
		add(40,20);
		int result =addAB();
		System.out.println(result);
		int resultAB = addAB(10,69);
		System.out.println(resultAB);
		
	}
	
	
	
	

	

}
