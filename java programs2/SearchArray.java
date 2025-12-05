package com.arraryclasses;

import java.util.Scanner;

public class SearchArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();

        int[] arr = new int[size];


        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }


        System.out.print("Enter the number to search: ");
        int n  = sc.nextInt();

        
        boolean found = false;

        for (int i = 0; i < size; i++) {
            if (arr[i] == n) {
                found = true;
                break;
            }
        }

        
        if (found) {
            System.out.println("Number " + n + " is present in the array.");
        } else {
            System.out.println("Number " + n + " is NOT present in the array.");
        }
    }
}
