package com.day3.flowcontrol.iterativestatements.dowhile;

//136. Program to take menu input repeatedly until "Exit" using do-while
//Key Points:
//1. Menu provides multiple options for user
//2. Loop continues until user chooses "Exit"
//3. Uses do-while to ensure menu shows at least once

import java.util.Scanner;

public class Q136MenuDoWhile {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     String choice;

     do {
         System.out.println("\nMenu:");
         System.out.println("1. Say Hello");
         System.out.println("2. Say Goodbye");
         System.out.println("3. Exit");
         System.out.print("Enter your choice: ");
         choice = sc.next();

         switch(choice) {
             case "1":
                 System.out.println("Hello!");
                 break;
             case "2":
                 System.out.println("Goodbye!");
                 break;
             case "3":
                 System.out.println("Exiting...");
                 break;
             default:
                 System.out.println("Invalid choice! Try again.");
         }
     } while(!choice.equals("3"));

     /*
      Example Runs:
      Input: 1
      Output: Hello!
      Input: 2
      Output: Goodbye!
      Input: 4
      Output: Invalid choice! Try again.
      Input: 3
      Output: Exiting...
     */
 }
}
