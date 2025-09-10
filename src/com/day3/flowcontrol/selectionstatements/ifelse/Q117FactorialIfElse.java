package com.day3.flowcontrol.selectionstatements.ifelse;
//117. Compute factorial of N using `if-else` for base cases (0! = 1).
import java.util.Scanner;

public class Q117FactorialIfElse {
	// Program: Compute factorial of N using if-else
	// Key Points:
	// 1. Factorial is defined as: n! = n × (n-1)!
	// 2. Base case: 0! = 1, 1! = 1
	// 3. Using if-else to handle base cases


	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a number: ");
	        int n = sc.nextInt();
	        long fact;

	        if (n == 0 || n == 1) {
	            fact = 1;   // base case
	        } else {
	            fact = 1;
	            for (int i = 2; i <= n; i++) {
	                fact *= i;   // multiply numbers from 2 to n
	            }
	        }

	        System.out.println("Factorial of " + n + " is: " + fact);

	        /*
	          Example Runs:
	          Input: 5
	          Output: Factorial of 5 is: 120

	          Input: 0
	          Output: Factorial of 0 is: 1

	          Input: 1
	          Output: Factorial of 1 is: 1
	        */
	    }
	}
