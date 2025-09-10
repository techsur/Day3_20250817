package com.day3.flowcontrol.selectionstatements.switchh;

//126. Program to print number of days in a month using switch
//Key Points:
//1. Uses month number (1-12) as input.
//2. February can have 28 or 29 days; here we mention 28 (ignoring leap year for simplicity).
//3. Default handles invalid month numbers.

import java.util.Scanner;

public class Q126DaysInMonthSwitch {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter month number (1-12): ");
     int month = sc.nextInt();

     switch(month) {
         case 1: case 3: case 5: case 7: case 8: case 10: case 12:
             System.out.println("31 days");
             break;
         case 4: case 6: case 9: case 11:
             System.out.println("30 days");
             break;
         case 2:
             System.out.println("28 or 29 days");
             break;
         default:
             System.out.println("Invalid month number!");
     }

     /*
      Example Runs:
      Input: 2
      Output: 28 or 29 days

      Input: 11
      Output: 30 days

      Input: 13
      Output: Invalid month number!
     */
 }
}
