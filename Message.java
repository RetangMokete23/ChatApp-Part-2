package com.retang.chatapp;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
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
                System.out.println("\n---REGISTER---");
                System.out.print("First Name: ");
                String firstName = input.nextLine();
                System.out.print("Last Name: ");
                String lastName = input.nextLine();
                System.out.print("Username (max 5 chars, must contain _): ");
                String username = input.nextLine();
                System.out.print("Password (8+ chars, Capital, number, Special): ");
                String password = input.nextLine();
                System.out.print("cellPhone (+27xxxxxxxxx): ");
                String cellPhone = input.nextLine();
                String result = login.registerUser(username, password, cellPhone, firstName, lastName);
                System.out.println("\n" + result);
            }
            else if (choice.equals("2")) {
                System.out.println("\n--- LOGIN ---");
                System.out.print("Username: ");
                String loginUser = input.nextLine();
                System.out.print("Password: ");
                String loginPass = input.nextLine();
                
                String fName = "";
                String lName = "";
                if (login.getRegisteredUser() != null) {
                    fName = login.getRegisteredUser().getFirstName();
                    lName = login.getRegisteredUser().getLastName();
                }
                
                String loginResult = login.returnLoginStatus(loginUser, loginPass, fName, lName);
                System.out.println("\n" + loginResult);
                
                if (loginResult.contains("Welcome")) {
                    System.out.println("\n*** Welcome to QuickChat ***");
                    ArrayList<Message> messages = new ArrayList<>();
                    boolean chatting = true;
                    
                    while (chatting) {
                        System.out.println("\n----- MESSAGE MENU -----");
                        System.out.println("1. Send Messages");
                        System.out.println("2. Show Recently Sent Messages");
                        System.out.println("3. Quit");
                        System.out.print("\nEnter choice (1-3): ");
                        
                        String msgChoice = input.nextLine();
                        
                        if (msgChoice.equals("1")) {
                            System.out.print("\nHow many messages do you want to send? ");
                            int numMessages = Integer.parseInt(input.nextLine());
                            
                            for (int i = 0; i < numMessages; i++) {
                                System.out.println("\n--- Message " + (i + 1) + " ---");
                                System.out.print("Message ID (max 10 chars): ");
                                String msgID = input.nextLine();
                                System.out.print("Recipient Cell (+... max 10 chars): ");
                                String recipient = input.nextLine();
                                System.out.print("Enter your message (max 250 chars): ");
                                String msgText = input.nextLine();
                                
                                Message msg = new Message(msgID, recipient, msgText);
                                String result = msg.sendMessage();
                                System.out.println("\n" + result);
                                
                                if (result.equals("Message ready to send.")) {
                                    System.out.println("\nWhat would you like to do?");
                                    System.out.println("1. Send Message");
                                    System.out.println("2. Disregard Message");
                                    System.out.println("3. Store Message");
                                    System.out.print("Enter choice (1-3): ");
                                    
                                    String action = input.nextLine();
                                    
                                    if (action.equals("1")) {
                                        messages.add(msg);
                                        System.out.println("Message successfully sent.");
                                    } else if (action.equals("2")) {
                                        System.out.println("Press 0 to delete the message.");
                                        String delete = input.nextLine();
                                        if (delete.equals("0")) {
                                            System.out.println("Message deleted.");
                                        }
                                    } else if (action.equals("3")) {
                                        messages.add(msg);
                                        System.out.println("Message successfully stored.");
                                    }
                                }
                            }
                        } else if (msgChoice.equals("2")) {
                            if (messages.isEmpty()) {
                                System.out.println("\nNo messages sent yet.");
                            } else {
                                System.out.println("\n----- ALL MESSAGES -----");
                                for (int i = 0; i < messages.size(); i++) {
                                    System.out.println("\n--- Message " + (i + 1) + " ---");
                                    System.out.println(messages.get(i).printMessages()); 
                                }
                                System.out.println("\nTotal messages: " + messages.size());
                            }
                        } else if (msgChoice.equals("3")) {
                            chatting = false;
                            System.out.println("\nGoodbye from QuickChat!");
                        } else {
                            System.out.println("\nInvalid choice. Enter 1, 2, or 3.");
                        }
                    }
                }
            }
            else if (choice.equals("3")) {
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