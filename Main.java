/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.retang.chatapp;
//ChatApp part 1 - complete working version
import java.util.Scanner;
// Main menu for ChatApp registration and Login
public class Main {
    public static void main(String[] args){
        Scanner input = new 
            Scanner(System.in);
        Login login = new Login();
        boolean running = true;
        
        System.out.println("*************************************************");
        while (running) {
            System.out.println("\n------ MAIN MENU-----");
            System.out.println("1. Register new account");
             System.out.println("2. Login");
              System.out.println("3. Exit");
              System.out.print("\nEnter choice (1-3):");
              String choice = input.nextLine();
              if (choice.equals("1")) {
                  // Registration
                  System.out.println("\n---REGISTER---");
                  System.out.print("First Name: ");
                  String FirstName = input.nextLine();
                  System.out.print("Last Name: ");
                   String lastName = input.nextLine();
                   System.out.print("Username (max 5 chars, must contain _): ");
                   String username = input.nextLine();
                   System.out.print("Password (8+ chars, Capital, number, Special): ");
                   String password = input.nextLine();
                   System.out.print("cellPhone (+27xxxxxxxxx): ");
                   String cellPhone = input.nextLine();
                   String result = login.registerUser(username, password, cellPhone, lastName, lastName);
                   System.out.println("\n" + result);
                   
              }
              else if (choice.equals("2")) {
                  //Login
                  System.out.println("\n---LOGIN---");
                  System.out.print("Username: ");
                  String loginUser = input.nextLine();
                  System.out.print("password: ");
                  String loginPass = input.nextLine();
                  //get names from registered user
                  String fName = "";
                  String lName = "";
                  if (login.getregisteredUser() != null) {
                      fName = login.getregisteredUser().getFirstName();
                      lName = login.getregisteredUser().getLastName();
                  }
        }
              else if (choice.equals("3")) {
                  //Exit
                  running = false;
                  System.out.println("\nGoodbye !");
              }
              else {
                  System.out.println("\nInvalid choice. Enter 1, 2, or 3.");
              }
    }
        input.close();
}
}
