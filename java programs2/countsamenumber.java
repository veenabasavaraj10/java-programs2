     package com.arraryclasses;

import java.util.Scanner;

public class countsamenumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the size of Array");
		int n = s.nextInt();
		int arr[] = new int[n];
		System.out.println("Enter the Array elements");
		for(int i =0; i<n; i++) {
			arr[i] = s.nextInt();
			
		}
		
		int count = 0;
		for(int i =0; i<n-1; i++) {
			if(arr[i] == arr[i+1]) {
				count++;
			}
		}
		
		System.out.println("Count of adjecent same elements="+ count);
	}

}
