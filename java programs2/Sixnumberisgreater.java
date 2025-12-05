package com.arraryclasses;

import java.util.Scanner;

public class Sixnumberisgreater {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s = new Scanner(System.in);
System.out.println("Enter the Num1:" );
int num1 = s.nextInt();
System.out.println("Enter the Num2:" );
int num2 = s.nextInt();

int difference;
if(num1 > num2) {
	difference = num1-num2;
	
} else {
	difference = num2-num1;
}

boolean result = (num1== 6)||(num2 == 6)||(num1 + num2 == 6)||(difference == 6);
System.out.println(result );

	}

}
