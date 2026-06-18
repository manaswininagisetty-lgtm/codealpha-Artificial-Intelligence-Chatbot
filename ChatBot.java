import java.util.HashMap;
import java.util.Map;

public class ChatBot {

    private Map<String, String> responses;

    public ChatBot() {

        responses = new HashMap<>();

        loadResponses();
    }

    private void loadResponses() {

        responses.put("hello",
                "Hello! How can I help you today?");

        responses.put("hi",
                "Hi! Nice to meet you.");

        responses.put("how are you",
                "I am doing great. Thanks for asking!");

        responses.put("what is java",
                "Java is an object-oriented programming language.");

        responses.put("what is oop",
                "OOP stands for Object-Oriented Programming.");

        responses.put("what is inheritance",
                "Inheritance allows one class to acquire properties of another class.");

        responses.put("what is polymorphism",
                "Polymorphism allows objects to behave in multiple forms.");

        responses.put("what is encapsulation",
                "Encapsulation hides data and provides controlled access.");

        responses.put("what is abstraction",
                "Abstraction hides implementation details and shows only functionality.");

        responses.put("who created java",
                "Java was developed by James Gosling at Sun Microsystems.");

        responses.put("what is codealpha",
                "CodeAlpha provides internships and project-based learning opportunities.");

        responses.put("thank you",
                "You're welcome!");

        responses.put("bye",
                "Goodbye! Have a great day.");
    }

    public String getResponse(String input) {

        input = input.toLowerCase().trim();

        if (responses.containsKey(input)) {
            return responses.get(input);
        }

        if (input.contains("java")) {
            return "Java is a powerful and platform-independent programming language.";
        }

        if (input.contains("internship")) {
            return "Internships help students gain practical industry experience.";
        }

        if (input.contains("project")) {
            return "Projects improve your programming and problem-solving skills.";
        }

        if (input.contains("college")) {
            return "College life is a great opportunity to learn and grow.";
        }

        if (input.contains("computer")) {
            return "Computers process data and execute instructions efficiently.";
        }

        if (input.contains("database")) {
            return "A database stores and manages structured information.";
        }

        if (input.contains("ai")) {
            return "Artificial Intelligence enables machines to simulate human intelligence.";
        }

        return "Sorry, I don't understand that. Please ask another question.";
    }
}