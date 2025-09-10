package com.day3.flowcontrol.iterativestatements.forloop;

//151. Program to print sum of series 1³ + 2³ + … + N³ using for loop
//Key Points:
//1. Loop from 1 to N
//2. Cube each number and add to sum
//3. Print final sum after loop

import java.util.Scanner;

public class Q151SumOfCubes {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter N: ");
     int N = sc.nextInt();
     int sum = 0;

     for(int i = 1; i <= N; i++) {
         sum += i * i * i; // cube of i
     }

     System.out.println("Sum of series 1³ + 2³ + ... + " + N + "³ = " + sum);

     /*
      Example Runs:
      Input: 3
      Output: Sum of series 1³ + 2³ + 3³ = 36 (1+8+27)

      Input: 4
      Output: Sum of series 1³ + 2³ + 3³ + 4³ = 100 (1+8+27+64)
     */
 }
}
