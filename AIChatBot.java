import java.util.Scanner;

public class AIChatBot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ChatBot bot = new ChatBot();

        System.out.println("==================================");
        System.out.println("       AI CHATBOT SYSTEM");
        System.out.println("==================================");

        System.out.println("Type 'bye' to exit.");
        System.out.println();

        while (true) {

            System.out.print("You : ");
            String userInput = sc.nextLine();

            String response =
                    bot.getResponse(userInput);

            System.out.println("Bot : " + response);

            if (userInput.equalsIgnoreCase("bye")) {
                break;
            }
        }

        System.out.println("\nChat Ended Successfully.");

        sc.close();
    }
}