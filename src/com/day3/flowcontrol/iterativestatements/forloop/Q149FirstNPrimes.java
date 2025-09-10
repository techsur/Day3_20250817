package com.day3.flowcontrol.iterativestatements.forloop;

//149. Program to print first N prime numbers using for loop
//Key Points:
//1. Start checking numbers from 2 onwards
//2. Use nested loop to check if a number is prime
//3. Continue until N prime numbers are printed

import java.util.Scanner;

public class Q149FirstNPrimes {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter N (number of primes to print): ");
     int N = sc.nextInt();

     int count = 0, num = 2;

     System.out.print("First " + N + " prime numbers: ");
     for(; count < N; num++) {
         boolean isPrime = true;
         for(int i = 2; i <= Math.sqrt(num); i++) {
             if(num % i == 0) {
                 isPrime = false;
                 break;
             }
         }
         if(isPrime) {
             System.out.print(num + " ");
             count++;
         }
     }

     /*
      Example Runs:
      Input: 5
      Output: First 5 prime numbers: 2 3 5 7 11

      Input: 10
      Output: First 10 prime numbers: 2 3 5 7 11 13 17 19 23 29
     */
 }
}
