package com.day3.flowcontrol.iterativestatements.whilee;

//133. Program to count frequency of each digit (0–9) in a number using while loop
//Key Points:
//1. Use n % 10 to extract last digit
//2. Increment count in an array of size 10 for each digit
//3. Remove last digit using n / 10 until n becomes 0

import java.util.Scanner;

public class Q133DigitFrequency {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter an integer: ");
     int n = sc.nextInt();
     int num = Math.abs(n); // handle negative numbers
     int[] freq = new int[10]; // index 0-9 for digits

     if(num == 0) { // special case
         freq[0] = 1;
     } else {
         while(num != 0) {
             int digit = num % 10;
             freq[digit]++;
             num = num / 10;
         }
     }

     System.out.println("Digit frequencies in " + n + ":");
     for(int i = 0; i < 10; i++) {
         if(freq[i] > 0) {
             System.out.println(i + ": " + freq[i]);
         }
     }

     /*
      Example Runs:
      Input: 112233
      Output:
      1: 2
      2: 2
      3: 2

      Input: 9070
      Output:
      0: 2
      7: 1
      9: 1
     */
 }
}
