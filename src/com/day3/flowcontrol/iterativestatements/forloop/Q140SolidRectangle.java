package com.day3.flowcontrol.iterativestatements.forloop;

//140. Program to print solid rectangle of '*' of size r x c using nested for loops
//Key Points:
//1. Outer loop runs for rows (r)
//2. Inner loop runs for columns (c)
//3. Prints '*' for each column, new line after each row

import java.util.Scanner;

public class Q140SolidRectangle {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter number of rows: ");
     int r = sc.nextInt();
     System.out.print("Enter number of columns: ");
     int c = sc.nextInt();

     for(int i = 1; i <= r; i++) { // rows
         for(int j = 1; j <= c; j++) { // columns
             System.out.print("* ");
         }
         System.out.println(); // new line after each row
     }

     /*
      Example Runs:
      Input: r=3, c=4
      Output:
      * * * * 
      * * * * 
      * * * * 

      Input: r=2, c=5
      Output:
      * * * * * 
      * * * * * 
     */
 }
}
