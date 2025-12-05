package com.arraryclasses;

import java.util.Scanner;

public class Ageprogram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
	Scanner s = new Scanner(System.in);
	System.out.println("Enter Age:" );
	int age = s.nextInt();
	
	if(age >= 0 && age <= 12) {
		System.out.println("Kid" );
	}else if (age >= 13 && age <= 19) {
		System.out.println("Teenager" );
	}else if (age >= 20 && age <= 40 ) {
		System.out.println("Youngster" );
	} else if (age >= 21 && age <= 55) {
		System.out.println("Aged Man" );
	}else {
		System.out.println("old Man" );
	}
	

	
	
	}

}
