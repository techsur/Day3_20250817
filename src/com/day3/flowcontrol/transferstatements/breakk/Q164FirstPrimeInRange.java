package com.day3.flowcontrol.transferstatements.breakk;

//164. Program to print first prime in range [L, R] and stop using break
//Key Points:
//1. Loop from L to R
//2. Check each number if prime
//3. Print first prime found and break loop

import java.util.Scanner;

public class Q164FirstPrimeInRange {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter L: ");
     int L = sc.nextInt();
     System.out.print("Enter R: ");
     int R = sc.nextInt();

     for(int i = L; i <= R; i++) {
         boolean isPrime = true;
         if(i < 2) continue; // skip numbers <2
         for(int j = 2; j*j <= i; j++) {
             if(i % j == 0) {
                 isPrime = false;
                 break;
             }
         }
         if(isPrime) {
             System.out.println("First prime in range: " + i);
             break; // stop after first prime
         }
     }

     /*
      Example Runs:
      Input: L=10, R=20
      Output: First prime in range: 11

      Input: L=1, R=5
      Output: First prime in range: 2
     */
 }
}
