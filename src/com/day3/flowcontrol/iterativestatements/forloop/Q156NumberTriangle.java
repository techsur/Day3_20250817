package com.day3.flowcontrol.iterativestatements.forloop;

//156. Program to print right-angled triangle of numbers using nested for loops
//Key Points:
//1. Outer loop controls the rows
//2. Inner loop prints numbers from 1 up to current row number
//3. Each row starts from 1

import java.util.Scanner;

public class Q156NumberTriangle {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter number of rows: ");
     int rows = sc.nextInt();

     for(int i = 1; i <= rows; i++) { // rows
         for(int j = 1; j <= i; j++) { // numbers in row
             System.out.print(j + " ");
         }
         System.out.println(); // new line after each row
     }

     /*
      Example Runs:
      Input: 5
      Output:
      1
      1 2
      1 2 3
      1 2 3 4
      1 2 3 4 5

      Input: 3
      Output:
      1
      1 2
      1 2 3
     */
 }
}
