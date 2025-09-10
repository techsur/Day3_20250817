package com.day3.flowcontrol.selectionstatements.ifelse;

//120. Program to classify grade (A/B/C/Fail) based on marks using if-else
//Key Points:
//1. Use if-else if-else chain to classify marks.
//2. Marks >= 90 → Grade A
// Marks >= 75 → Grade B
// Marks >= 50 → Grade C
// Marks < 50  → Fail
//3. Order of conditions matters: check higher marks first.

import java.util.Scanner;

public class Q120GradeClassification {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter marks (0-100): ");
     int marks = sc.nextInt();
     String grade;

     if (marks >= 90) {
         grade = "A";
     } else if (marks >= 75) {
         grade = "B";
     } else if (marks >= 50) {
         grade = "C";
     } else {
         grade = "Fail";
     }

     System.out.println("Grade: " + grade);

     /*
      Example Runs:
      Input: 95
      Output: Grade: A

      Input: 80
      Output: Grade: B

      Input: 60
      Output: Grade: C

      Input: 40
      Output: Grade: Fail
     */
 }
}
