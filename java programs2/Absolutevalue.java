package com.arraryclasses;

import java.util.Scanner;

public class Absolutevalue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter the number:");
		
		int num = s.nextInt();
		if(num < 0) {
			System.out.println("It is the Absolute value = "+" "+(-num));	
		}else {
			System.out.println("It is not Absolute value ");
		}
		
	}

}
