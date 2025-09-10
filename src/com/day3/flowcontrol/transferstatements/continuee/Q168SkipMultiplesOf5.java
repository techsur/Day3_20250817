package com.day3.flowcontrol.transferstatements.continuee;

//168. Program to print numbers 1 to N but skip multiples of 5 using continue
//Key Points:
//1. Loop from 1 to N
//2. Use continue to skip numbers divisible by 5
//3. Print other numbers

import java.util.Scanner;

public class Q168SkipMultiplesOf5 {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter N: ");
     int N = sc.nextInt();

     for(int i = 1; i <= N; i++) {
         if(i % 5 == 0) continue; // skip multiples of 5
         System.out.print(i + " ");
     }

     /*
      Example Runs:
      Input: N=15
      Output: 1 2 3 4 6 7 8 9 11 12 13 14

      Input: N=10
      Output: 1 2 3 4 6 7 8 9
     */
 }
}
