package com.day3.flowcontrol.iterativestatements.foreach;

//158. Program to find maximum and minimum in an array using enhanced for loop
//Key Points:
//1. Initialize max and min with first element
//2. Traverse array using enhanced for loop
//3. Update max and min if a larger/smaller element is found

import java.util.Scanner;

public class Q158MaxMinEnhancedFor {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter number of elements: ");
     int n = sc.nextInt();
     int[] arr = new int[n];

     System.out.println("Enter elements:");
     for(int i = 0; i < n; i++) 
    	 arr[i] = sc.nextInt();

     int max = arr[0], min = arr[0];

     for(int num : arr) { // enhanced for loop
         if(num > max) max = num;
         if(num < min) min = num;
     }

     System.out.println("Maximum element: " + max);
     System.out.println("Minimum element: " + min);

     /*
      Example Runs:
      Input: 5 3 8 1 4
      Output: Maximum element: 8
              Minimum element: 1

      Input: 10 7 2 9 5
      Output: Maximum element: 10
              Minimum element: 2
     */
 }
}
