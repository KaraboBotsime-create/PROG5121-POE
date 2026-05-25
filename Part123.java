/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.part123;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;

/**
 *
 * @author Student
 */

class Message {

    private String messageID;
    private int messageNumber;
    private String recipient;
    private String messageText;

    private static int totalMessagesSent = 0;

    public Message(String messageID, String recipient, String messageText) {
        this.messageID = messageID;
        this.recipient = recipient;
        this.messageText = messageText;
    }

    // makes sure number is really South African format
    public boolean checkReceiptCell() {

        if (!recipient.startsWith("+27")) {
            return false;
        }

        String numbersOnly = recipient.substring(3);

        if (!numbersOnly.matches("[0-9]+")) {
            return false;
        }

        return numbersOnly.length() == 9;
    }

    public void setMessageNumber(int num) {
        this.messageNumber = num;
    }

    // creates a simple message hash for tracking
    public String createMessageHash() {

        String[] words = messageText.trim().split(" ");

        String first = words[0].toUpperCase();
        String last = words[words.length - 1].toUpperCase();

        return (messageID.substring(0, 2)
                + ":" + messageNumber
                + ":" + first + last).toUpperCase();
    }

    // lets user decide what to do with the message
    public String sendMessage() {

        Scanner input = new Scanner(System.in);

        System.out.println("\nWhat do you want to do with this message?");
        System.out.println("1 - Send it");
        System.out.println("2 - Save it for later");
        System.out.println("0 - Delete it");

        System.out.print("Your choice: ");
        String choice = input.nextLine();

        if (choice.equals("1")) {
            totalMessagesSent++;
            return "Message sent successfully";

        } else if (choice.equals("2")) {
            return "Message saved for later";

        } else {
            return "Message deleted";
        }
    }

    public void printMessages() {

        System.out.println("\n----- Message Info -----");
        System.out.println("ID: " + messageID);
        System.out.println("Number: " + messageNumber);
        System.out.println("To: " + recipient);
        System.out.println("Message: " + messageText);
        System.out.println("Hash: " + createMessageHash());
        System.out.println("Total sent so far: " + totalMessagesSent);
    }

    public static int returnTotalMessages() {
        return totalMessagesSent;
    }
}

public class Part123{

    static Scanner scanner = new Scanner(System.in);

    static String name;
    static String surname;
    static String username;
    static String password;

    static boolean loggedIn = false;

    static ArrayList<Message> sentMessages = new ArrayList<>();

    public static void main(String[] args) {

        Random rand = new Random();

        System.out.println("=================================");
        System.out.println("WELCOME TO QUICK CHAT");
        System.out.println("=================================");

        register();
        login();

        if (loggedIn) {
            messageMenu(rand);
        }
    }

    // user creates account
    public static void register() {

        System.out.println("\n--- Register ---");

        System.out.print("First name: ");
        name = scanner.nextLine();

        System.out.print("Last name: ");
        surname = scanner.nextLine();

        System.out.print("Username: ");
        username = scanner.nextLine();

        System.out.print("Password: ");
        password = scanner.nextLine();

        System.out.println("You're all set! Registration complete.");
    }

    // user logs in
    public static void login() {

        System.out.println("\n--- Login ---");

        System.out.print("Username: ");
        String user = scanner.nextLine();

        System.out.print("Password: ");
        String pass = scanner.nextLine();

        if (user.equals(username) && pass.equals(password)) {

            loggedIn = true;

            System.out.println("\nLogin successful!");
            System.out.println("Welcome to Quick Chat, " + name + " " + surname);

        } else {
            System.out.println("Wrong username or password. Try again next time.");
        }
    }

    // main message system
    public static void messageMenu(Random rand) {

        System.out.print("\nHow many messages do you want to send? ");
        int limit = Integer.parseInt(scanner.nextLine());

        int count = 0;

        while (true) {

            System.out.println("\n------ MENU ------");
            System.out.println("1 - Send message");
            System.out.println("2 - Recently sent (coming soon)");
            System.out.println("3 - Quit");

            System.out.print("Choose: ");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {

                if (count >= limit) {
                    System.out.println("You’ve reached your message limit.");
                    continue;
                }

                count++;

                String messageID = String.valueOf(
                        1000000000L + (long)(rand.nextDouble() * 9000000000L)
                );

                System.out.print("Enter number (+27...): ");
                String recipient = scanner.nextLine();

                System.out.print("Type your message: ");
                String text = scanner.nextLine();

                if (text.length() > 250) {
                    System.out.println("Please keep your message under 250 characters.");
                    continue;
                }

                Message msg = new Message(messageID, recipient, text);
                msg.setMessageNumber(count);

                if (!msg.checkReceiptCell()) {
                    System.out.println("That number doesn't look right. It must start with +27.");
                    continue;
                }

                String result = msg.sendMessage();
                System.out.println(result);

                if (result.contains("sent")) {
                    msg.printMessages();
                    sentMessages.add(msg);
                }

            } else if (choice.equals("2")) {

                System.out.println("Coming soon... feature still in progress.");

            } else if (choice.equals("3")) {

                System.out.println("Goodbye!");
                System.out.println("Total messages sent: "
                        + Message.returnTotalMessages());
                break;

            } else {
                System.out.println("Please choose a valid option.");
            }
        }
    }
}