package com.day3.flowcontrol.transferstatements.breakk;

//165. Program to search an element in 2D array and exit both loops using labeled break
//Key Points:
//1. Use nested loops to traverse 2D array
//2. Use a label for outer loop
//3. If element found, print position and break both loops using label

import java.util.Scanner;

public class Q165Search2DArray {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter number of rows: ");
     int rows = sc.nextInt();
     System.out.print("Enter number of columns: ");
     int cols = sc.nextInt();

     int[][] arr = new int[rows][cols];
     System.out.println("Enter elements:");
     for(int i = 0; i < rows; i++)
         for(int j = 0; j < cols; j++)
             arr[i][j] = sc.nextInt();

     System.out.print("Enter element to search: ");
     int target = sc.nextInt();
     boolean found = false;

     search:
     for(int i = 0; i < rows; i++) { // labeled outer loop
         for(int j = 0; j < cols; j++) {
             if(arr[i][j] == target) {
                 System.out.println("Element found at position: (" + i + "," + j + ")");
                 found = true;
                 break search; // exit both loops
             }
         }
     }

     if(!found) System.out.println("Element not found.");

     /*
      Example Runs:
      Input: arr= {{1,2},{3,4}}, target=3
      Output: Element found at position: (1,0)

      Input: arr= {{5,6},{7,8}}, target=9
      Output: Element not found.
     */
 }
}
