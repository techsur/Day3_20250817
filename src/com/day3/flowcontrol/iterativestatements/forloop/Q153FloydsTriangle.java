package com.day3.flowcontrol.iterativestatements.forloop;

//153. Program to print Floyd's triangle using nested for loops
//Key Points:
//1. Floyd's triangle is a right-angled triangle with consecutive numbers
//2. Outer loop controls rows, inner loop prints numbers
//3. Maintain a counter to keep track of numbers

import java.util.Scanner;

public class Q153FloydsTriangle {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter number of rows: ");
     int rows = sc.nextInt();

     int num = 1; // counter for numbers
     for(int i = 1; i <= rows; i++) { // rows
         for(int j = 1; j <= i; j++) { // columns
             System.out.print(num + " ");
             num++;
         }
         System.out.println(); // new line after each row
     }

     /*
      Example Runs:
      Input: 5
      Output:
      1
      2 3
      4 5 6
      7 8 9 10
      11 12 13 14 15

      Input: 3
      Output:
      1
      2 3
      4 5 6
     */
 }
}
