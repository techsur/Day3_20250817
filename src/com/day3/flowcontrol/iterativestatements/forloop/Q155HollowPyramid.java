package com.day3.flowcontrol.iterativestatements.forloop;

//155. Program to print hollow pyramid using nested for loops
//Key Points:
//1. Pyramid has '*' only on borders and spaces inside
//2. Outer loop iterates rows, first inner loop prints spaces
//3. Second inner loop prints '*' at borders, spaces inside

import java.util.Scanner;

public class Q155HollowPyramid {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter pyramid height: ");
     int h = sc.nextInt();

     for(int i = 1; i <= h; i++) { // rows
         // print leading spaces
         for(int j = 1; j <= h - i; j++) System.out.print(" ");

         for(int k = 1; k <= (2*i - 1); k++) {
             if(k == 1 || k == (2*i - 1) || i == h)
                 System.out.print("*");
             else
                 System.out.print(" ");
         }
         System.out.println();
     }

     /*
      Example Runs:
      Input: h=4
      Output:
         *
        * *
       *   *
      *******

      Input: h=5
      Output:
          *
         * *
        *   *
       *     *
      *********
     */
 }
}
