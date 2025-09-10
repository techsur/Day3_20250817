package com.day3.flowcontrol.iterativestatements.forloop;

//139. Program to print multiplication tables 1..10 using nested for loops
//Key Points:
//1. Outer loop iterates numbers 1 to 10
//2. Inner loop prints multiplication table for each number
//3. Nested loops allow generating full set of tables

public class Q139MultiplicationTables {
 public static void main(String[] args) {
     for(int i = 1; i <= 10; i++) { // Outer loop: numbers 1 to 10
         System.out.println("Multiplication table for " + i + ":");
         for(int j = 1; j <= 10; j++) { // Inner loop: 1 to 10
             System.out.println(i + " x " + j + " = " + (i * j));
         }
         System.out.println(); // blank line between tables
     }

     /*
      Example Output (first 2 tables shown):
      Multiplication table for 1:
      1 x 1 = 1
      1 x 2 = 2
      ...
      1 x 10 = 10

      Multiplication table for 2:
      2 x 1 = 2
      2 x 2 = 4
      ...
      2 x 10 = 20
     */
 }
}
