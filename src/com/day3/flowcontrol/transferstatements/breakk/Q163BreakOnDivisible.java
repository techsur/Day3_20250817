package com.day3.flowcontrol.transferstatements.breakk;

//163. Program to print numbers 1 to 100 but stop if number divisible by 37 using break
//Key Points:
//1. Use for loop from 1 to 100
//2. Check if current number divisible by 37
//3. If divisible, break loop, else print number

public class Q163BreakOnDivisible {
 public static void main(String[] args) {
     for(int i = 1; i <= 100; i++) {
         if(i % 37 == 0) 
        	 break; // stop loop
         System.out.print(i + " ");
     }

     /*
      Output:
      1 2 3 4 5 6 7 8 9 10 11 12 13 14 15 16 17 18 19 20 21 22 23 24 25 26 27 28 29 30 31 32 33 34 35 36
      Explanation: stops at 37
     */
 }
}
