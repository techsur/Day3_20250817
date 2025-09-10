package com.day3.flowcontrol.iterativestatements.forloop;

//154. Program to print hollow rectangle using nested for loops
//Key Points:
//1. Rectangle has border of '*' and empty inside
//2. Outer loop runs for rows, inner loop runs for columns
//3. Print '*' if on border, else print space

import java.util.Scanner;

public class Q154HollowRectangle {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter number of rows: ");
     int r = sc.nextInt();
     System.out.print("Enter number of columns: ");
     int c = sc.nextInt();

     for(int i = 1; i <= r; i++) {
         for(int j = 1; j <= c; j++) {
             if(i == 1 || i == r || j == 1 || j == c)
                 System.out.print("*");
             else
                 System.out.print(" ");
         }
         System.out.println();
     }

     /*
      Example Runs:
      Input: r=4, c=6
      Output:
      ******
      *    *
      *    *
      ******

      Input: r=3, c=5
      Output:
      *****
      *   *
      *****
     */
 }
}
