package com.day3.flowcontrol.selectionstatements.ifelse;

//122. Program to determine quadrant of a point (x, y) using if-else
//Key Points:
//1. Quadrant rules:
// - x > 0 && y > 0 → Quadrant I
// - x < 0 && y > 0 → Quadrant II
// - x < 0 && y < 0 → Quadrant III
// - x > 0 && y < 0 → Quadrant IV
//2. Handle axes separately if x==0 or y==0.

import java.util.Scanner;

public class Q122PointQuadrant {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter x-coordinate: ");
     int x = sc.nextInt();

     System.out.print("Enter y-coordinate: ");
     int y = sc.nextInt();

     if (x > 0 && y > 0) {
         System.out.println("Point (" + x + "," + y + ") is in Quadrant I");
     } else if (x < 0 && y > 0) {
         System.out.println("Point (" + x + "," + y + ") is in Quadrant II");
     } else if (x < 0 && y < 0) {
         System.out.println("Point (" + x + "," + y + ") is in Quadrant III");
     } else if (x > 0 && y < 0) {
         System.out.println("Point (" + x + "," + y + ") is in Quadrant IV");
     } else if (x == 0 && y != 0) {
         System.out.println("Point lies on Y-axis");
     } else if (y == 0 && x != 0) {
         System.out.println("Point lies on X-axis");
     } else {
         System.out.println("Point is at the Origin");
     }

     /*
      Example Runs:
      Input: x=5, y=10
      Output: Point (5,10) is in Quadrant I

      Input: x=-3, y=7
      Output: Point (-3,7) is in Quadrant II

      Input: x=0, y=0
      Output: Point is at the Origin

      Input: x=0, y=5
      Output: Point lies on Y-axis
     */
 }
}
