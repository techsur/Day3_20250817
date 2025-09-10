package com.day3.flowcontrol.selectionstatements.ifelse;

//119. Program to find largest among 3 numbers using nested if-else
//Key Points:
//1. Nested if-else means one if-else block inside another.
//2. First compare two numbers, then compare the result with the third.
//3. Helps avoid multiple conditions in one line.

import java.util.Scanner;

public class Q119LargestOfThree {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter first number: ");
     int a = sc.nextInt();

     System.out.print("Enter second number: ");
     int b = sc.nextInt();

     System.out.print("Enter third number: ");
     int c = sc.nextInt();

     int largest;

     if (a > b) {
         if (a > c) {
             largest = a;
         } else {
             largest = c;
         }
     } else {
         if (b > c) {
             largest = b;
         } else {
             largest = c;
         }
     }

     System.out.println("Largest number is: " + largest);

     /*
      Example Runs:
      Input: 10 20 15
      Output: Largest number is: 20

      Input: 50 40 30
      Output: Largest number is: 50

      Input: 5 8 12
      Output: Largest number is: 12
     */
 }
}
