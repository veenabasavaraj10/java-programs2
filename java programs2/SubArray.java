//package com.arraryclasses;
//
//public class SubArray {
//
//	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		int arr [] = {12,34,56,78,89};
//		
//		System.out.println("Enter the start index");
//		take from scanner
//		System.out.println("Enter the start index");
//		SubArray.sArray(arr,2,5);
//	}
	
//	public  static int[] sArray(int myarr[], int sindex, int eindex) {
		
//		write logic

 
//	}
//}


package com.arraryclasses;

import java.util.Scanner;

public class SubArray {

   public static void main(String[] args) {
	   Scanner s = new Scanner(System.in);
	   int[] myarr = {12,23,34,45,56,67,78};
	   
	   System.out.println("Enter start index");
	   int startindex = s.nextInt();
	   System.out.println("Enter End  index");
	   int endindex = s.nextInt();
	   
	   SubArray.Array(myarr, startindex, endindex);
	   
   }
   
   public static void  Array(int myarr[], int startindex, int endindex) {
	   for(int i = startindex; i<= endindex; i++) {
		   System.out.println(myarr[i]);
	   }
   }
}

