package com.day3.flowcontrol.iterativestatements.forloop;

//144. Program to implement bubble sort using nested for loops
//Key Points:
//1. Compare adjacent elements and swap if out of order
//2. Largest element "bubbles" to end in each pass
//3. Outer loop runs n-1 times, inner loop runs n-i-1 times

import java.util.Scanner;

public class Q144BubbleSort {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter number of elements: ");
     int n = sc.nextInt();
     int[] arr = new int[n];

     System.out.println("Enter elements:");
     for(int i = 0; i < n; i++) arr[i] = sc.nextInt();

     // Bubble sort
     for(int i = 0; i < n-1; i++) {
         for(int j = 0; j < n-i-1; j++) {
             if(arr[j] > arr[j+1]) { // swap if out of order
                 int temp = arr[j];
                 arr[j] = arr[j+1];
                 arr[j+1] = temp;
             }
         }
     }

     System.out.println("Sorted array:");
     for(int num : arr) System.out.print(num + " ");

     /*
      Example Runs:
      Input: 5 3 8 1 4
      Output: Sorted array: 1 3 4 5 8

      Input: 10 7 2 9 5
      Output: Sorted array: 2 5 7 9 10
     */
 }
}
