import java.util.Scanner;
import java.time.LocalTime;

public class AIChatbot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("       CODEALPHA AI CHATBOT      ");
        System.out.println("=================================");
        System.out.println("Type 'bye' to exit the chatbot.\n");

        while (true) {

            System.out.print("You: ");
            String userInput = sc.nextLine().toLowerCase();

            // Exit condition
            if (userInput.equals("bye")) {
                System.out.println("Bot: Goodbye! Have a wonderful day.");
                break;
            }

            // Greetings
            else if (userInput.contains("hi") || userInput.contains("hello")) {
                System.out.println("Bot: Hello! How can I help you today?");
            }

            // Asking chatbot status
            else if (userInput.contains("how are you")) {
                System.out.println("Bot: I am doing great. Thank you for asking!");
            }

            // Chatbot name
            else if (userInput.contains("your name")) {
                System.out.println("Bot: My name is CodeAlpha AI Chatbot.");
            }

            // Java related question
            else if (userInput.contains("java")) {
                System.out.println("Bot: Java is a powerful object-oriented programming language.");
            }

            // Internship related question
            else if (userInput.contains("internship")) {
                System.out.println("Bot: Internships help students gain practical experience and improve skills.");
            }

            // College related question
            else if (userInput.contains("college")) {
                System.out.println("Bot: College life is a great combination of learning and personal growth.");
            }

            // Time feature
            else if (userInput.contains("time")) {
                System.out.println("Bot: Current time is " + LocalTime.now());
            }

            // Thank you response
            else if (userInput.contains("thank")) {
                System.out.println("Bot: You're welcome! Happy to help.");
            }

            // Help feature
            else if (userInput.contains("help")) {
                System.out.println("Bot: You can ask me about Java, internships, college, time, or greetings.");
            }

            // Unknown questions
            else {
                System.out.println("Bot: Sorry, I don't understand that. Please try another question.");
            }
        }

        sc.close();
    }
}