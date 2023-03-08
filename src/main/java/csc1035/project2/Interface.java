package csc1035.project2;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Interface { // This is the class that actually runs the program.

    /**
     * Simply replaces 'System.out.println(()' with 'print()', for ease of programming.
     * @param string The string to be printed.
     */
    public static void print(String string) {
        System.out.println(string);
    }

    /**
     * This is the main method, which handles all the menus.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        boolean validate = false;
        String choice = "";

        while (running) { // Sets the program to loop until the user asks to exit.
            // This section of code displays the menu to the user and then handles their input.
            print("----------------------------------------");
            print("Please select an option:");
            print("[1] Take a quiz");
            print("[2] Create/edit a quiz");
            print("[3] Create/edit a question");
            print("[4] See list of questions");
            print("[5] Exit");

            while (!validate) { // Asks the user to select an option until they enter a valid input.
                List<String> validChoices = Arrays.asList("1", "2", "3", "4", "5");
                choice = scanner.nextLine();
                if (validChoices.contains(choice)) {
                    validate = true;
                } else {
                    print("> Error: Enter a valid input.");
                }
            }

            /* Note: switch/case block does work, but the methods I need to call don't exist yet.
            switch (choice) {
                case "1" -> generateQuiz();
                case "2" -> createOrEditQuiz();
                case "3" -> createOrEditQuestion();
                case "4" -> listQuestions();
                case "5" -> running = false;
            }
            */
        }
        print("> Terminating program.");
    }
}
