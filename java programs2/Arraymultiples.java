package com.arraryclasses;



import java.util.Scanner;

public class Arraymultiples{

	public static void printMultiples(int arr[]) {
		

		int count = 0;
		
		for(int num : arr) {
			if(num % 5 ==   0) {
				count++;
			}
		}
		
		System.out.println(count);
	}
public static void main(String[]args) {
	Scanner s = new Scanner (System.in);
	System.out.println("enter size of the array");
	int n = s.nextInt();
	
	int arr[]= new int[n];
	System.out.println("Enter"+" "+n+" "+"elements");
	for(int i =0; i <n; i++) {
		arr[i] = s.nextInt();
	}
	printMultiples(arr);
	
	
}
	
	
	
	
	
}

