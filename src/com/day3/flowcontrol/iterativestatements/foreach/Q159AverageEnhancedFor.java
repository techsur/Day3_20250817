package com.day3.flowcontrol.iterativestatements.foreach;

//159. Program to compute average of array elements using enhanced for loop
//Key Points:
//1. Sum all elements using enhanced for loop
//2. Divide sum by number of elements to get average

import java.util.Scanner;

public class Q159AverageEnhancedFor {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter number of elements: ");
     int n = sc.nextInt();
     double[] arr = new double[n];

     System.out.println("Enter elements:");
     for(int i = 0; i < n; i++) 
    	 arr[i] = sc.nextDouble();

     double sum = 0;
     for(double num : arr) sum += num; // enhanced for loop

     double average = sum / n;
     System.out.println("Average of array elements: " + average);

     /*
      Example Runs:
      Input: 5 2 4 6 8 10
      Output: Average of array elements: 6.0

      Input: 3 1.5 2.5 3.5
      Output: Average of array elements: 2.5
     */
 }
}
