package com.day3.flowcontrol.iterativestatements.forloop;

//143. Program to print diamond pattern using nested for loops
//Key Points:
//1. Diamond consists of a centered pyramid on top and inverted pyramid below
//2. Use nested loops: first for spaces, second for stars
//3. Outer loop runs for top and bottom halves separately

import java.util.Scanner;

public class Q143DiamondPattern {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter diamond height (half, i.e., rows for top half): ");
     int h = sc.nextInt();

     // Top half pyramid
     for(int i = 1; i <= h; i++) {
         for(int j = 1; j <= h - i; j++) System.out.print(" ");
         for(int k = 1; k <= 2*i - 1; k++) System.out.print("*");
         System.out.println();
     }

     // Bottom half inverted pyramid
     for(int i = h - 1; i >= 1; i--) {
         for(int j = 1; j <= h - i; j++) System.out.print(" ");
         for(int k = 1; k <= 2*i - 1; k++) System.out.print("*");
         System.out.println();
     }

     /*
      Example Runs:
      Input: h=4
      Output:
         *
        ***
       *****
      *******
       *****
        ***
         *

      Input: h=3
      Output:
        *
       ***
      *****
       ***
        *
     */
 }
}
