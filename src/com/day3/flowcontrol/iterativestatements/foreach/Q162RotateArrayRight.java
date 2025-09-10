package com.day3.flowcontrol.iterativestatements.foreach;

//162. Program to rotate an array right by k positions using for-each helper logic
//Key Points:
//1. Right rotation moves elements to the right by k positions
//2. Use temporary array to store rotated values
//3. Use enhanced for loop to copy back to original array

import java.util.Scanner;

public class Q162RotateArrayRight {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter number of elements: ");
     int n = sc.nextInt();
     int[] arr = new int[n];

     System.out.println("Enter elements:");
     for(int i = 0; i < n; i++) arr[i] = sc.nextInt();

     System.out.print("Enter number of positions to rotate right: ");
     int k = sc.nextInt();
     k = k % n; // handle k > n

     int[] rotated = new int[n];
     for(int i = 0; i < n; i++) {
         rotated[(i + k) % n] = arr[i]; // compute rotated positions
     }

     // copy back using enhanced for (helper logic)
     int index = 0;
     for(int val : rotated) arr[index++] = val;

     System.out.print("Array after right rotation by " + k + " positions: ");
     for(int val : arr) System.out.print(val + " ");

     /*
      Example Runs:
      Input: arr=1 2 3 4 5, k=2
      Output: Array after right rotation by 2 positions: 4 5 1 2 3

      Input: arr=10 20 30 40, k=1
      Output: Array after right rotation by 1 positions: 40 10 20 30
     */
 }
}
