// Simple Rule-Based ChatBot in Java

import java.util.Scanner;

public class CustomerChatBot {

    public static void main(String[] args) {

        // Scanner object for input
        Scanner sc = new Scanner(System.in);

        String message;

        System.out.println("===== Customer ChatBot =====");

        while (true) {

            // Take input from user
            System.out.print("\nYou: ");
            message = sc.nextLine();

            // Convert input to lowercase
            message = message.toLowerCase();

            // Greeting
            if (message.contains("hello") || message.contains("hi")) {

                System.out.println("Bot: Hello! How can I help you?");
            }

            // Product Query
            else if (message.contains("product")) {

                System.out.println("Bot: We provide laptops, mobiles and accessories.");
            }

            // Service Query
            else if (message.contains("service")) {

                System.out.println("Bot: We provide 24x7 customer support.");
            }

            // Price Query
            else if (message.contains("price")) {

                System.out.println("Bot: Product prices start from Rs. 10,000.");
            }

            // Contact Query
            else if (message.contains("contact")) {

                System.out.println("Bot: Contact us at support@gmail.com");
            }

            // Exit Chat
            else if (message.contains("bye")) {

                System.out.println("Bot: Thank You! Visit Again.");

                break;
            }

            // Unknown Query
            else {

                System.out.println("Bot: Sorry, I don't understand.");
            }
        }

        sc.close();
    }
}