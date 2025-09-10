package com.day3.flowcontrol.iterativestatements.forloop;

//152. Program to print Pascal's triangle using nested for loops
//Key Points:
//1. Each row starts and ends with 1
//2. Inner elements are sum of two elements above it
//3. Use nested loops: outer for rows, inner for spaces and values

import java.util.Scanner;

public class Q152PascalsTriangle {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter number of rows: ");
     int rows = sc.nextInt();

     for(int i = 0; i < rows; i++) {
         // Print leading spaces
         for(int j = 0; j < rows - i - 1; j++) System.out.print(" ");

         int number = 1;
         for(int j = 0; j <= i; j++) {
             System.out.print(number + " ");
             number = number * (i - j) / (j + 1); // calculate next value
         }
         System.out.println();
     }

     /*
      Example Runs:
      Input: 5
      Output:
          1
         1 1
        1 2 1
       1 3 3 1
      1 4 6 4 1

      Input: 3
      Output:
        1
       1 1
      1 2 1
     */
 }
}
