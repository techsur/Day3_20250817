package com.day3.flowcontrol.iterativestatements.dowhile;

//135. Number guessing game using do-while loop until correct
//Key Points:
//1. Random number is generated between 1 and 100
//2. User keeps guessing until the correct number is entered
//3. Provides hints if guess is too low or too high

import java.util.Scanner;
import java.util.Random;

public class Q135NumberGuessingGame {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     Random rand = new Random();
     int target = rand.nextInt(100) + 1; // random number 1-100
     int guess;

     System.out.println("Guess the number between 1 and 100:");

     do {
         System.out.print("Enter your guess: ");
         guess = sc.nextInt();

         if(guess < target) {
             System.out.println("Too low! Try again.");
         } else if(guess > target) {
             System.out.println("Too high! Try again.");
         } else {
             System.out.println("Congratulations! You guessed it right.");
         }
     } while(guess != target);

     /*
      Example Runs:
      Target: 42
      Input: 10 -> Too low! Try again.
      Input: 50 -> Too high! Try again.
      Input: 42 -> Congratulations! You guessed it right.
     */
 }
}
