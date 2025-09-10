package com.day3.flowcontrol.selectionstatements.ifelse;

//121. Program to check if a year is a leap year using if-else
//Key Points:
//1. Leap year rules:
// - Divisible by 4 AND not divisible by 100 OR divisible by 400
//2. Use if-else to determine the condition.

import java.util.Scanner;

public class Q121LeapYearCheck {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter a year: ");
     int year = sc.nextInt();

     if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
         System.out.println(year + " is a Leap Year.");
     } else {
         System.out.println(year + " is not a Leap Year.");
     }
 
     /*
      Example Runs:
      Input: 2020
      Output: 2020 is a Leap Year.

      Input: 1900
      Output: 1900 is not a Leap Year.

      Input: 2000
      Output: 2000 is a Leap Year.

      Input: 2023
      Output: 2023 is not a Leap Year.
     */
 }
}
