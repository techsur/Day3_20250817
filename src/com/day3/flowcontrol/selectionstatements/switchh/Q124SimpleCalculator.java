package com.day3.flowcontrol.selectionstatements.switchh;

//124. Program to build a simple calculator using switch
//Key Points:
//1. Supports addition, subtraction, multiplication, division, and remainder
//2. Uses switch-case to choose operation based on user input
//3. Handles division by zero separately

import java.util.Scanner;

public class Q124SimpleCalculator {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter first number: ");
     double num1 = sc.nextDouble();

     System.out.print("Enter second number: ");
     double num2 = sc.nextDouble();

     System.out.println("Choose operation: +, -, *, /, %");
     char op = sc.next().charAt(0);

     double result;

     switch(op) {
         case '+':
             result = num1 + num2;
             System.out.println("Result: " + result);
             break;
         case '-':
             result = num1 - num2;
             System.out.println("Result: " + result);
             break;
         case '*':
             result = num1 * num2;
             System.out.println("Result: " + result);
             break;
         case '/':
             if(num2 != 0) {
                 result = num1 / num2;
                 System.out.println("Result: " + result);
             } else {
                 System.out.println("Error: Division by zero!");
             }
             break;
         case '%':
             if(num2 != 0) {
                 result = num1 % num2;
                 System.out.println("Result: " + result);
             } else {
                 System.out.println("Error: Division by zero!");
             }
             break;
         default:
             System.out.println("Invalid operation!");
     }

     /*
      Example Runs:
      Input: 10 5 +
      Output: Result: 15.0

      Input: 20 4 /
      Output: Result: 5.0

      Input: 8 0 /
      Output: Error: Division by zero!

      Input: 9 4 %
      Output: Result: 1.0
     */
 }
}
