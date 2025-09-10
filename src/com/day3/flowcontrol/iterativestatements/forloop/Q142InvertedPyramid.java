package com.day3.flowcontrol.iterativestatements.forloop;

//142. Program to print inverted pyramid of height h using nested for loops
//Key Points:
//1. Outer loop iterates from row 1 to h
//2. First inner loop prints leading spaces for alignment
//3. Second inner loop prints '*' decreasing by 2 per row

import java.util.Scanner;

public class Q142InvertedPyramid {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter pyramid height: ");
     int h = sc.nextInt();

     for(int i = 1; i <= h; i++) { // rows
         // print leading spaces
         for(int j = 1; j < i; j++) {
             System.out.print(" ");
         }
         // print stars
         for(int k = 1; k <= (2*(h - i) + 1); k++) {
             System.out.print("*");
         }
         System.out.println(); // new line after each row
     }

     /*
      Example Runs:
      Input: h=4
      Output:
      *******
       *****
        ***
         *

      Input: h=5
      Output:
      *********
       *******
        *****
         ***
          *
     */
 }
}
