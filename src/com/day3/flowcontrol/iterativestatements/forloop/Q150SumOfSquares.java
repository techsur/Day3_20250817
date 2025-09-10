package com.day3.flowcontrol.iterativestatements.forloop;

//150. Program to print sum of series 1² + 2² + … + N² using for loop
//Key Points:
//1. Loop from 1 to N
//2. Square each number and add to sum
//3. Print final sum after loop

import java.util.Scanner;

public class Q150SumOfSquares {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter N: ");
     int N = sc.nextInt();
     int sum = 0;

     for(int i = 1; i <= N; i++) {
         sum += i * i;
     }

     System.out.println("Sum of series 1² + 2² + ... + " + N + "² = " + sum);

     /*
      Example Runs:
      Input: 5
      Output: Sum of series 1² + 2² + ... + 5² = 55 (1+4+9+16+25)

      Input: 3
      Output: Sum of series 1² + 2² + ... + 3² = 14 (1+4+9)
     */
 }
}
