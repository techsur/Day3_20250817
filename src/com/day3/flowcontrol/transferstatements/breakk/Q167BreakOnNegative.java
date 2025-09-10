package com.day3.flowcontrol.transferstatements.breakk;

//167. Program to print numbers until first negative is encountered using break
//Key Points:
//1. Read numbers from user input
//2. Loop through numbers
//3. Print each number until a negative is found, then break

import java.util.Scanner;

public class Q167BreakOnNegative {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.println("Enter numbers (terminate with any non-number input):");
     while(sc.hasNextInt()) {
         int num = sc.nextInt();
         if(num < 0) break; // stop on negative
         System.out.print(num + " ");
     }

     /*
      Example Runs:
      Input: 5 10 7 -3 8
      Output: 5 10 7

      Input: 1 2 3 0 -1
      Output: 1 2 3 0
     */
 }
}
