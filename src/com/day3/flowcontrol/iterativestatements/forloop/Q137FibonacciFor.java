package com.day3.flowcontrol.iterativestatements.forloop;

//137. Program to generate first N Fibonacci numbers using for loop
//Key Points:
//1. Fibonacci series: 0, 1, 1, 2, 3, 5, 8, ...
//2. Loop runs N times to generate N numbers
//3. Each number is sum of previous two

import java.util.Scanner;

public class Q137FibonacciFor {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter N (number of Fibonacci numbers): ");
     int N = sc.nextInt();

     int a = 0, b = 1;

     System.out.print("First " + N + " Fibonacci numbers: ");
     for(int i = 1; i <= N; i++) {
         System.out.print(a + " ");
         int next = a + b;
         a = b;
         b = next;
     }

     /*
      Example Runs:
      Input: 7
      Output: First 7 Fibonacci numbers: 0 1 1 2 3 5 8

      Input: 10
      Output: First 10 Fibonacci numbers: 0 1 1 2 3 5 8 13 21 34
     */
 }
}
