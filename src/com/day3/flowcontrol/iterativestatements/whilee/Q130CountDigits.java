package com.day3.flowcontrol.iterativestatements.whilee;

//130. Program to count digits of an integer using while loop
//Key Points:
//1. Divide the number by 10 repeatedly until it becomes 0
//2. Increment a counter in each iteration to get total digits
//3. Works for positive and negative numbers

import java.util.Scanner;

public class Q130CountDigits {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter an integer: ");
     int n = sc.nextInt();
     int original = n;
     int count = 0;

     if(n == 0) { // special case
         count = 1;
     } else {
         n = Math.abs(n); // make positive
         while (n != 0) {
             n = n / 10;
             count++;
         }
     }

     System.out.println("Number of digits in " + original + " is: " + count);

     /*
      Example Runs:
      Input: 12345
      Output: Number of digits in 12345 is: 5

      Input: -907
      Output: Number of digits in -907 is: 3

      Input: 0
      Output: Number of digits in 0 is: 1
     */
 }
}
