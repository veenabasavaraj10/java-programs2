package com.arraryclasses;

public class Arraywithoutloop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 int arr[] = {6, 8,5,4};
 
 boolean result = (arr.length >= 1 && ( arr[0]==6||(arr[arr.length-1]==0)));
 System.out.println(result );
}
}