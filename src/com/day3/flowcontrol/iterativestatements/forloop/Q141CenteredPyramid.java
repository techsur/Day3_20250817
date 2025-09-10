package com.day3.flowcontrol.iterativestatements.forloop;

//141. Program to print centered pyramid of height h using nested for loops
//Key Points:
//1. Outer loop iterates over each row
//2. First inner loop prints spaces to center the pyramid
//3. Second inner loop prints '*' increasing by 2 per row

import java.util.Scanner;

public class Q141CenteredPyramid {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter pyramid height: ");
     int h = sc.nextInt();

     for(int i = 1; i <= h; i++) { // rows
         // print spaces
         for(int j = 1; j <= h - i; j++) {
             System.out.print(" ");
         }
         // print stars
         for(int k = 1; k <= (2*i - 1); k++) {
             System.out.print("*");
         }
         System.out.println(); // new line after each row
     }

     /*
      Example Runs:
      Input: h=4
      Output:
         *
        ***
       *****
      *******

      Input: h=5
      Output:
          *
         ***
        *****
       *******
      *********
     */
 }
}
