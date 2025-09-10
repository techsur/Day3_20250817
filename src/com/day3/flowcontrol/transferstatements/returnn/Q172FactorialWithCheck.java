package com.day3.flowcontrol.transferstatements.returnn;

//172. Program to compute factorial using a method with early return for large input
//Key Points:
//1. Factorial grows fast; check input > 20 to prevent long overflow
//2. Use return to exit method early with message
//3. Otherwise, compute factorial normally

import java.util.Scanner;

public class Q172FactorialWithCheck {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter a number to compute factorial: ");
     int n = sc.nextInt();

     long result = factorial(n);
     if(result != -1)
         System.out.println(n + "! = " + result);
 }

 static long factorial(int n) {
     if(n < 0) {
         System.out.println("Factorial not defined for negative numbers.");
         return -1;
     }
     if(n > 20) { // early return to prevent overflow
         System.out.println("Input too large, cannot compute factorial safely.");
         return -1;
     }
     long fact = 1;
     for(int i = 1; i <= n; i++) fact *= i;
     return fact;
 }

 /*
  Example Runs:
  Input: n=5
  Output: 5! = 120

  Input: n=25
  Output: Input too large, cannot compute factorial safely.

  Input: n=-3
  Output: Factorial not defined for negative numbers.
 */
}
