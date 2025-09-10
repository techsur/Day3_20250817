package com.day3.flowcontrol.iterativestatements.dowhile;

//134. Program to read integers until 0 using do-while and print sum
//Key Points:
//1. Use do-while loop to ensure at least one input is read
//2. Sum numbers until user enters 0
//3. 0 is not included in the sum

import java.util.Scanner;

public class Q134SumUntilZero {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     int sum = 0;
     int num;

     do {
         System.out.print("Enter an integer (0 to stop): ");
         num = sc.nextInt();
         sum += num; // sum includes current number
     } while (num != 0);

     sum -= 0; // remove the last 0 (optional, already 0 added)
     System.out.println("Sum of entered numbers: " + sum);

     /*
      Example Runs:
      Input: 5 10 3 0
      Output: Sum of entered numbers: 18

      Input: 7 2 8 0
      Output: Sum of entered numbers: 17
     */
 }
}
