package com.arraryclasses;

import java.util.Scanner;

public class PrimewithLoop {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		System.out.println("Enter the Number" );
		int num = s.nextInt();
		
		boolean isPrime = true;
		
		if(num <= 1) {
			isPrime = false;
			
		}else {
			int i =2;
			while(i <= num/2) {
				if(num % i==0) {
					isPrime = false;
					break;
				}
				i++;
			}
		}
		if(isPrime)
		System.out.println(num+" "+"is  a prime Number" );
		else
			System.out.println(num+" "+"is  not a prime Number" );	
	}

}
