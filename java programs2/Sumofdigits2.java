package com.arraryclasses;

import java.util.Scanner;

public class Sumofdigits2 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter the number" );
		int Number = s.nextInt();
		
		int sum = 0;
		
		while(Number > 0 ) {
			int digit = Number % 10;
			
			sum += digit;
			
			Number = Number/10;
			
		}
		System.out.println("Sum of the digits is:"+" "+ sum );
	}

}
