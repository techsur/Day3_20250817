package com.day3.flowcontrol.transferstatements.returnn;

//170. Program to implement linear search with early return when element is found
//Key Points:
//1. Traverse array using for loop
//2. If target element is found, print position and return immediately
//3. If loop completes without finding, print "not found"

import java.util.Scanner;

public class Q170LinearSearchEarlyReturn {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter number of elements: ");
     int n = sc.nextInt();
     int[] arr = new int[n];

     System.out.println("Enter elements:");
     for(int i = 0; i < n; i++) arr[i] = sc.nextInt();

     System.out.print("Enter element to search: ");
     int target = sc.nextInt();

     for(int i = 0; i < n; i++) {
         if(arr[i] == target) {
             System.out.println("Element found at index: " + i);
             return; // early return
         }
     }

     System.out.println("Element not found.");

     /*
      Example Runs:
      Input: arr=5 3 8 1 4, target=8
      Output: Element found at index: 2

      Input: arr=2 4 6 8, target=5
      Output: Element not found.
     */
 }
}
