package com.day3.flowcontrol.iterativestatements.whilee;

//132. Program to compute GCD of two numbers using Euclid's algorithm with while loop
//Key Points:
//1. Euclid's algorithm: GCD(a, b) = GCD(b, a % b) until b becomes 0
//2. Use while loop to repeat modulus operation
//3. Works for positive integers

import java.util.Scanner;

public class Q132GCDWhile {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter first number: ");
     int a = sc.nextInt();

     System.out.print("Enter second number: ");
     int b = sc.nextInt();

     int x = Math.abs(a);
     int y = Math.abs(b);

     while (y != 0) {
         int temp = y;
         y = x % y;
         x = temp;
     }

     System.out.println("GCD of " + a + " and " + b + " is: " + x);

     /*
      Example Runs:
      Input: 36 60
      Output: GCD of 36 and 60 is: 12

      Input: 25 10
      Output: GCD of 25 and 10 is: 5

      Input: 17 13
      Output: GCD of 17 and 13 is: 1
     */
 }
}
