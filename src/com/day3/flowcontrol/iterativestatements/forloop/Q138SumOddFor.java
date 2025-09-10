package com.day3.flowcontrol.iterativestatements.forloop;

//138. Program to sum all odd numbers ≤ N using for loop
//Key Points:
//1. Loop from 1 to N
//2. Check if number is odd using num % 2 != 0
//3. Add odd numbers to sum

import java.util.Scanner;

public class Q138SumOddFor {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter N: ");
     int N = sc.nextInt();
     int sum = 0;

     for(int i = 1; i <= N; i += 2) { // increment by 2 to consider only odd numbers
         sum += i;
     }

     System.out.println("Sum of all odd numbers ≤ " + N + " is: " + sum);

     /*
      Example Runs:
      Input: 10
      Output: Sum of all odd numbers ≤ 10 is: 25 (1+3+5+7+9)

      Input: 7
      Output: Sum of all odd numbers ≤ 7 is: 16 (1+3+5+7)
     */
 }
}
