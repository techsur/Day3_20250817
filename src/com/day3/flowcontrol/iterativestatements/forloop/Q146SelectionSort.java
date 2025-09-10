package com.day3.flowcontrol.iterativestatements.forloop;

//146. Program to implement selection sort using for loop
//Key Points:
//1. Divide array into sorted and unsorted parts
//2. Find minimum element in unsorted part
//3. Swap minimum with first element of unsorted part
//4. Repeat for all elements

import java.util.Scanner;

public class Q146SelectionSort {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter number of elements: ");
     int n = sc.nextInt();
     int[] arr = new int[n];

     System.out.println("Enter elements:");
     for(int i = 0; i < n; i++) arr[i] = sc.nextInt();

     // Selection sort
     for(int i = 0; i < n-1; i++) {
         int minIndex = i;
         for(int j = i+1; j < n; j++) {
             if(arr[j] < arr[minIndex]) minIndex = j;
         }
         // Swap
         int temp = arr[i];
         arr[i] = arr[minIndex];
         arr[minIndex] = temp;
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
