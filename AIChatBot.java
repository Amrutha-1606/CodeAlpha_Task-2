package chatbot;
import java.util.Scanner;

class ChatBot {

    public String getResponse(String input) {

        input = input.toLowerCase();

        if (input.contains("hello") || input.contains("hi")) {
            return "Hello! Welcome to AI Chatbot.";
        }

        else if (input.contains("name")) {
            return "My name is CodeAlpha AI Chatbot.";
        }

        else if (input.contains("how are you")) {
            return "I am fine. Thank you for asking!";
        }

        else if (input.contains("java")) {
            return "Java is a popular object-oriented programming language.";
        }

        else if (input.contains("oop")) {
            return "OOP stands for Object-Oriented Programming.";
        }

        else if (input.contains("internship")) {
            return "Internships help students gain practical experience.";
        }

        else if (input.contains("college")) {
            return "Education is the key to success.";
        }

        else if (input.contains("bye")) {
            return "Goodbye! Have a great day.";
        }

        else {
            return "Sorry, I don't understand your question.";
        }
    }
}

public class AIChatBot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ChatBot bot = new ChatBot();

        System.out.println("==================================");
        System.out.println("      AI CHATBOT SYSTEM");
        System.out.println("Type 'bye' to exit.");
        System.out.println("==================================");

        while (true) {

            System.out.print("\nYou: ");
            String userInput = sc.nextLine();

            String response = bot.getResponse(userInput);

            System.out.println("Bot: " + response);

            if (userInput.equalsIgnoreCase("bye")) {
                break;
            }
        }

        sc.close();
    }
}
