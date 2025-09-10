package com.day3.flowcontrol.selectionstatements.ifelse;

//123. Program to check character type: vowel/consonant/digit/special using if-else
//Key Points:
//1. Vowels: a, e, i, o, u (both lowercase and uppercase)
//2. Consonants: letters not vowels
//3. Digit: 0-9
//4. Special characters: anything not letter or digit

import java.util.Scanner;

public class Q123CharTypeCheck {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter a character: ");
     char ch = sc.next().charAt(0);

     if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) { // Letter
         if (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u' ||
             ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
             System.out.println(ch + " is a Vowel");
         } else {
             System.out.println(ch + " is a Consonant");
         }
     } else if (ch >= '0' && ch <= '9') { // Digit
         System.out.println(ch + " is a Digit");
     } else { // Special character
         System.out.println(ch + " is a Special Character");
     }

     /*
      Example Runs:
      Input: a
      Output: a is a Vowel

      Input: G
      Output: G is a Consonant

      Input: 7
      Output: 7 is a Digit

      Input: @
      Output: @ is a Special Character
     */
 }
}
