// Simple Java Chatbot Program

import java.util.Scanner;

public class ChatBot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String userInput;

        System.out.println("===== Welcome to Customer ChatBot =====");

        while (true) {

            // Take user input
            System.out.print("\nYou: ");
            userInput = sc.nextLine();

            // Convert input to lowercase
            userInput = userInput.toLowerCase();

            // Product Information
            if (userInput.contains("product")) {

                System.out.println("Bot: We provide laptops, mobiles and accessories.");
            }

            // Service Details
            else if (userInput.contains("service")) {

                System.out.println("Bot: We provide 24x7 customer support service.");
            }

            // Price Information
            else if (userInput.contains("price")) {

                System.out.println("Bot: Prices start from Rs. 10,000.");
            }

            // Contact Information
            else if (userInput.contains("contact")) {

                System.out.println("Bot: Contact us at support@gmail.com");
            }

            // Exit Chat
            else if (userInput.contains("bye")) {

                System.out.println("Bot: Thank You!");

                break;
            }

            // Default Reply
            else {

                System.out.println("Bot: Sorry, I did not understand.");
            }
        }

        sc.close();
    }
}