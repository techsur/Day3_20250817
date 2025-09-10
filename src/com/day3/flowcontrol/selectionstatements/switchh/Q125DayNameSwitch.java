package com.day3.flowcontrol.selectionstatements.switchh;

//125. Program to print day name given day number (1–7) using switch
//Key Points:
//1. Maps numbers 1–7 to days of the week.
//2. Uses switch-case for selection.
//3. Default handles invalid numbers.

import java.util.Scanner;

public class Q125DayNameSwitch {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter day number (1-7): ");
     int day = sc.nextInt();

     switch(day) {
         case 1:
             System.out.println("Sunday");
             break;
         case 2:
             System.out.println("Monday");
             break;
         case 3:
             System.out.println("Tuesday");
             break;
         case 4:
             System.out.println("Wednesday");
             break;
         case 5:
             System.out.println("Thursday");
             break;
         case 6:
             System.out.println("Friday");
             break;
         case 7:
             System.out.println("Saturday");
             break;
         default:
             System.out.println("Invalid day number!");
     }

     /*
      Example Runs:
      Input: 3
      Output: Tuesday

      Input: 7
      Output: Saturday

      Input: 10
      Output: Invalid day number!
     */
 }
}
