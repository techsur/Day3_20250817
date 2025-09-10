package com.day3.flowcontrol.iterativestatements.forloop;

//148. Program to print all prime numbers ≤ N using for loop
//Key Points:
//1. A prime number > 1 has no divisors other than 1 and itself
//2. Use nested loop to check divisibility
//3. Outer loop runs from 2 to N

import java.util.Scanner;

public class Q148PrimeNumbers {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter N: ");
     int N = sc.nextInt();

     System.out.print("Prime numbers ≤ " + N + ": ");
     for(int i = 2; i <= N; i++) { // check each number
         boolean isPrime = true;
         for(int j = 2; j <= Math.sqrt(i); j++) { // check divisibility
             if(i % j == 0) {
                 isPrime = false;
                 break;
             }
         }
         if(isPrime) 
        	 System.out.print(i + " ");
     }

     /*
      Example Runs:
      Input: 10
      Output: Prime numbers ≤ 10: 2 3 5 7

      Input: 20
      Output: Prime numbers ≤ 20: 2 3 5 7 11 13 17 19
     */
 }
}
