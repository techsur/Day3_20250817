package com.day3.flowcontrol.selectionstatements.ifelse;

import java.util.Scanner;

public class Q118EvenOddCheck {
	// 118. Program to check if number is even or odd using if-else
	// Key Points:
	// 1. A number is EVEN if divisible by 2 (n % 2 == 0).
	// 2. A number is ODD if remainder is 1 (n % 2 != 0).
	// 3. if-else helps us choose between two possible outputs.


	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a number: ");
	        int n = sc.nextInt();

	        if (n % 2 == 0) {
	            System.out.println(n + " is Even.");
	        } else {
	            System.out.println(n + " is Odd.");
	        }

	        /*
	         Example Runs:
	         Input: 10
	         Output: 10 is Even.

	         Input: 7
	         Output: 7 is Odd.
	        */
	    }
	}
