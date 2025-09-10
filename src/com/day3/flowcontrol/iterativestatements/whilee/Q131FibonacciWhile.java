package com.day3.flowcontrol.iterativestatements.whilee;

//131. Program to print Fibonacci series up to N using while loop
//Key Points:
//1. Fibonacci series: 0, 1, 1, 2, 3, 5, 8, ...
//2. Each number is sum of previous two
//3. Loop continues until next number exceeds N

import java.util.Scanner;

public class Q131FibonacciWhile {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter N (upper limit): ");
     int N = sc.nextInt();

     int a = 0, b = 1;
     System.out.print("Fibonacci series up to " + N + ": ");

     while (a <= N) {
         System.out.print(a + " ");
         int next = a + b;
         a = b;
         b = next;
     }

     /*
      Example Runs:
      Input: 10
      Output: Fibonacci series up to 10: 0 1 1 2 3 5 8 

      Input: 20
      Output: Fibonacci series up to 20: 0 1 1 2 3 5 8 13 
     */
 }
}
