package com.day3.flowcontrol.iterativestatements.forloop;

//145. Program to implement insertion sort using for loop
//Key Points:
//1. Traverse array from second element
//2. Compare current element with previous elements and shift them right if greater
//3. Insert current element at correct position

import java.util.Scanner;

public class Q145InsertionSort {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter number of elements: ");
     int n = sc.nextInt();
     int[] arr = new int[n];

     System.out.println("Enter elements:");
     for(int i = 0; i < n; i++) arr[i] = sc.nextInt();

     // Insertion sort
     for(int i = 1; i < n; i++) {
         int key = arr[i];
         int j = i - 1;
         while(j >= 0 && arr[j] > key) { // shift elements greater than key
             arr[j+1] = arr[j];
             j--;
         }
         arr[j+1] = key; // insert key at correct position
     }

     System.out.println("Sorted array:");
     for(int num : arr) System.out.print(num + " ");

     /*
      Example Runs:
      Input: 5 2 9 1 6
      Output: Sorted array: 1 2 5 6 9

      Input: 10 4 3 7
      Output: Sorted array: 3 4 7 10
     */
 }
}
