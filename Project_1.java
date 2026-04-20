/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.project_1;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class Project_1 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String storedName = "";
        String storedSurname = "";
        String storedUsername = "";
        String storedPassword = "";

        boolean isRegistered = false;

        while (true) {
                             
            //user chooses option//
            
            System.out.println("\n=================================");
            System.out.println("WELCOME TO THE SYSTEM");
            System.out.println("1. REGISTER (Create your account)");
            System.out.println("2. LOGIN (Access your account)");
            System.out.println("3. EXIT ");

            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer//

            
            if (choice == 1) {

                System.out.println("\n--- REGISTER HERE ---");

                System.out.print("Enter First Name: ");
                storedName = scanner.nextLine();

                System.out.print("Enter Last name: ");
                storedSurname = scanner.nextLine();

                // username validation//
                while (true) {
                    System.out.print("Create Username: ");
                    storedUsername = scanner.nextLine();

                    if (storedUsername.contains("_") && storedUsername.length() <= 5) {
                        System.out.println("Username accepted!");
                        break;
                    } else {
                        System.out.println("Invalid username! Try again.");
                    }
                }

                // password validation//
                while (true) {
                    System.out.print("Create Password: ");
                    storedPassword = scanner.nextLine();

                    boolean hasUpper = storedPassword.matches(".*[A-Z].*");
                    boolean hasNumber = storedPassword.matches(".*[0-9].*");
                    boolean hasSpecial = storedPassword.matches(".*[!@#$%^&*()].*");
                    boolean hasLength = storedPassword.length() >= 8;

                    if (hasUpper && hasNumber && hasSpecial && hasLength) {
                        System.out.println("Password accepted!");
                        break;
                    } else {
                        System.out.println("INVALID FORMAT PLEASE ENTER CORRECT PASSWORD");
                    }
                }

                isRegistered = true;
                System.out.println("\nRegistration successful!");
            }
                           //user logins//
            
            else if (choice == 2) {

                System.out.println("\n--- LOGIN HERE ---");

                if (!isRegistered) {
                    System.out.println("You must register first before logging in.");
                    continue;
                }
                System.out.print("Enter First Name :");
                String name = scanner.nextLine();
                
                System.out.print("Enter Last Name :");
                String lname = scanner.nextLine();
                        
                System.out.print("Enter Username: ");
                String loginUser = scanner.nextLine();

                System.out.print("Enter Password: ");
                String loginPass = scanner.nextLine();

                if (loginUser.equals(storedUsername) && loginPass.equals(storedPassword)) {
                    System.out.println("\nLogin successful!");
                    System.out.println("Welcome " + storedName + " " + storedSurname);
                } else {
                    System.out.println("Login failed. Wrong details.");
                }
            }

            
            else if (choice == 3) {
                System.out.println("SEE NEXT TIME");
                break;
            }

            //else ivalid userName
            else {
                System.out.println("Invalid choice. Please select 1, 2, or 3.");
            }
        }
    }
}