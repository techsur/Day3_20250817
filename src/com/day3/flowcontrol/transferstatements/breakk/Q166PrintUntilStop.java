package com.day3.flowcontrol.transferstatements.breakk;

//166. Program to print words from a sentence until the word "STOP" using break
//Key Points:
//1. Split sentence into words
//2. Traverse words using for-each loop
//3. Print each word until "STOP" is encountered, then break

import java.util.Scanner;

public class Q166PrintUntilStop {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter a sentence: ");
     String sentence = sc.nextLine();

     for(String word : sentence.split(" ")) { // for-each word
         if(word.equals("STOP")) break; // stop at "STOP"
         System.out.print(word + " ");
     }

     /*
      Example Runs:
      Input: Hello world STOP this should not print
      Output: Hello world

      Input: Java is fun STOP learning
      Output: Java is fun
     */
 }
}
