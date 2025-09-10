package com.day3.flowcontrol.iterativestatements.whilee;

//129. Program to reverse digits of an integer using while loop
//Key Points:
//1. Extract last digit using n % 10
//2. Build reversed number by multiplying previous result by 10 and adding last digit
//3. Remove last digit using n / 10 until n becomes 0

import java.util.Scanner;

public class Q129ReverseInteger {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter an integer: ");
     int n = sc.nextInt();
     int original = n;
     int reversed = 0;

     while (n != 0) {
         int digit = n % 10;       // get last digit
         reversed = reversed * 10 + digit; // append digit
         n = n / 10;               // remove last digit
     }

     System.out.println("Reversed number of " + original + " is: " + reversed);

     /*
      Example Runs:
      Input: 12345
      Output: Reversed number of 12345 is: 54321

      Input: 907
      Output: Reversed number of 907 is: 709

      Input: 0
      Output: Reversed number of 0 is: 0
     */
 }
}
