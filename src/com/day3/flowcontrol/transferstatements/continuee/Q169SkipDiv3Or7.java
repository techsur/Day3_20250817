package com.day3.flowcontrol.transferstatements.continuee;

//169. Program to print numbers 1 to 100, skipping those divisible by 3 or 7 using continue
//Key Points:
//1. Loop from 1 to 100
//2. Use continue to skip numbers divisible by 3 or 7
//3. Print remaining numbers

public class Q169SkipDiv3Or7 {
 public static void main(String[] args) {
     for(int i = 1; i <= 100; i++) {
         if(i % 3 == 0 || i % 7 == 0) continue; // skip divisible by 3 or 7
         System.out.print(i + " ");
     }

     /*
      Output:
      1 2 4 5 8 10 11 13 16 17 19 20 22 23 25 26 29 31 32 34 37 38 40 41 43 44 46 47 50 52 53 55 58 59 61 62 64 65 67 68 71 73 74 76 79 80 82 83 85 86 88 89 92 94 95 97 100
      Explanation: numbers divisible by 3 or 7 are skipped
     */
 }
}
