package com.day3.flowcontrol.iterativestatements.forloop;

//147. Program to implement iterative binary search using for loop
//Key Points:
//1. Binary search requires a sorted array
//2. Compare middle element with target
//3. Reduce search space by half in each iteration
//4. Use for loop instead of while

import java.util.Scanner;
import java.util.Arrays;

public class Q147IterativeBinarySearch {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter number of elements: ");
     int n = sc.nextInt();
     int[] arr = new int[n];

     System.out.println("Enter elements (unsorted):");
     for(int i = 0; i < n; i++) arr[i] = sc.nextInt();

     Arrays.sort(arr); // Binary search needs sorted array
     System.out.println("Sorted array: " + Arrays.toString(arr));

     System.out.print("Enter element to search: ");
     int target = sc.nextInt();

     int left = 0, right = n - 1;
     boolean found = false;

     for(; left <= right;) { // iterative search using for
         int mid = left + (right - left) / 2;
         if(arr[mid] == target) {
             found = true;
             System.out.println("Element found at index: " + mid);
             break;
         } else if(arr[mid] < target) {
             left = mid + 1;
         } else {
             right = mid - 1;
         }
     }

     if(!found) System.out.println("Element not found.");

     /*
      Example Runs:
      Input: 5 2 9 1 6, search 9
      Sorted array: [1, 2, 5, 6, 9]
      Output: Element found at index: 4

      Input: 10 4 3 7, search 5
      Sorted array: [3, 4, 7, 10]
      Output: Element not found.
     */
 }
}
