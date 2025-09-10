package com.day3.flowcontrol.selectionstatements.switchh;

//128. Program to classify a character (uppercase, lowercase, digit) using switch
//Key Points:
//1. Uses switch with ranges by converting char to int for ASCII comparison.
//2. Uppercase: 'A'-'Z', Lowercase: 'a'-'z', Digit: '0'-'9'.
//3. Default handles special characters.

import java.util.Scanner;

public class Q128CharClassificationSwitch {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter a character: ");
     char ch = sc.next().charAt(0);

     switch(ch) {
         // Uppercase letters
         case 'A': case 'B': case 'C': case 'D': case 'E': case 'F': case 'G': case 'H':
         case 'I': case 'J': case 'K': case 'L': case 'M': case 'N': case 'O': case 'P':
         case 'Q': case 'R': case 'S': case 'T': case 'U': case 'V': case 'W': case 'X':
         case 'Y': case 'Z':
             System.out.println(ch + " is an Uppercase letter");
             break;

         // Lowercase letters
         case 'a': case 'b': case 'c': case 'd': case 'e': case 'f': case 'g': case 'h':
         case 'i': case 'j': case 'k': case 'l': case 'm': case 'n': case 'o': case 'p':
         case 'q': case 'r': case 's': case 't': case 'u': case 'v': case 'w': case 'x':
         case 'y': case 'z':
             System.out.println(ch + " is a Lowercase letter");
             break;

         // Digits
         case '0': case '1': case '2': case '3': case '4': case '5': case '6': case '7':
         case '8': case '9':
             System.out.println(ch + " is a Digit");
             break;

         default:
             System.out.println(ch + " is a Special Character");
     }

     /*
      Example Runs:
      Input: G
      Output: G is an Uppercase letter

      Input: k
      Output: k is a Lowercase letter

      Input: 5
      Output: 5 is a Digit

      Input: #
      Output: # is a Special Character
     */
 }
}
