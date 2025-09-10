package com.day3.flowcontrol.iterativestatements.foreach;

//157. Program to count vowels in a string using enhanced for loop
//Key Points:
//1. Convert string to char array to use enhanced for loop
//2. Check each character if it's a vowel (a, e, i, o, u)
//3. Count vowels and print total

import java.util.Scanner;

public class Q157CountVowels {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter a string: ");
     String str = sc.nextLine();

     int count = 0;
     for(char ch : str.toCharArray()) { // enhanced for loop
         if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
            ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
             count++;
         }
     }

     System.out.println("Number of vowels: " + count);

     /*
      Example Runs:
      Input: Hello World
      Output: Number of vowels: 3

      Input: OpenAI
      Output: Number of vowels: 3
     */
 }
}
