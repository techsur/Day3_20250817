package com.day3.flowcontrol.selectionstatements.switchh;

//127. Program to evaluate simple expression (+, −, *, /, %) using switch
//Key Points:
//1. Takes two numbers and an operator as input.
//2. Supports addition, subtraction, multiplication, division, remainder.
//3. Handles division by zero for / and %.

import java.util.Scanner;

public class Q127SimpleExpressionSwitch {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter first number: ");
     double num1 = sc.nextDouble();

     System.out.print("Enter second number: ");
     double num2 = sc.nextDouble();

     System.out.print("Enter operator (+, -, *, /, %): ");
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
             System.out.println("Invalid operator!");
     }

     /*
      Example Runs:
      Input: 10 5 +
      Output: Result: 15.0

      Input: 20 4 /
      Output: Result: 5.0

      Input: 9 0 %
      Output: Error: Division by zero!

      Input: 8 3 *
      Output: Result: 24.0
     */
 }
}
