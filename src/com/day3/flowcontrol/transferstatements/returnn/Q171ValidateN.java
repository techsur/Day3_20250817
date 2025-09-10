package com.day3.flowcontrol.transferstatements.returnn;

//171. Program to validate that n >= 2; if invalid, return early with message
//Key Points:
//1. Check input at the beginning
//2. Use return to stop execution if invalid
//3. Continue program only if input is valid

import java.util.Scanner;

public class Q171ValidateN {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter a number n (>=2): ");
     int n = sc.nextInt();

     if(n < 2) {
         System.out.println("Invalid input! n must be >= 2.");
         return; // early return
     }

     // Continue program for valid n
     System.out.println("Valid input: n = " + n);
     System.out.println("Example operation: n squared = " + (n * n));

     /*
      Example Runs:
      Input: n=1
      Output: Invalid input! n must be >= 2.

      Input: n=5
      Output: Valid input: n = 5
              Example operation: n squared = 25
     */
 }
}
