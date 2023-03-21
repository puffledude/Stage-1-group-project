package csc1035.project2;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.hibernate.transform.Transformers;
import csc1035.project2.Question;


import javax.persistence.criteria.CriteriaBuilder;
import java.util.*;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;

public class Interface { // This is the class that actually runs the program.

    /**
     * Simply replaces 'System.out.println(()' with 'print()', for ease of programming.
     *
     * @param string The string to be printed.
     */
    public static void print(String string) {
        System.out.println(string);
    }

    /**
     * This is the main method, which handles all the menus.
     */

    static boolean validate;
    static String choice = "";
    static Scanner scanner = new Scanner(System.in);
    static List<String> validChoices;

    public static void main(String[] args) {
        java.util.logging.Logger.getLogger("org.hibernate").setLevel(Level.SEVERE); // Removes the red Hibernate messages from the terminal
        boolean running = true;
        DB db = new DB();
        while (running) { // Sets the program to loop until the user asks to exit.
            // This section of code displays the menu to the user and then handles their input.
            print("----------------------------------------");
            print("Please select an option:");
            print("[1] Take a quiz");
            print("[2] Create a quiz");
            print("[3] Edit a quiz");
            print("[4] Create a question");
            print("[5] Edit a question");
            print("[6] See list of questions");
            print("[7] Exit");

            validate = false;
            while (!validate) { // Asks the user to select an option until they enter a valid input.
                validChoices = Arrays.asList("1", "2", "3", "4", "5", "6", "7");
                choice = scanner.nextLine();
                if (validChoices.contains(choice)) {
                    validate = true;
                } else {
                    print("> Error: Enter a valid input.");
                }
            }

            switch (choice) {
                case "1" -> generateQuiz();
                case "2" -> createQuiz();
                case "3" -> editQuiz();
                case "4" -> createQuestion(db);
                case "5" -> editQuestion();
                case "6" -> listQuestions(db);
                case "7" -> running = false;
            }

        }
        print("> Terminating program.");
    }

    /**
     * Method to list all questions in the database
     * @param db Instance of the DB class
     */
    private static void listQuestions(DB db) {

        print("----------------------------------------");
        print("Please select which questions to list:");
        print("[1] Multiple choice questions");
        print("[2] Short answer questions");
        print("[3] All questions (by topic)");
        print("[4] All questions");

        validate = false;
        while (!validate) { // Asks the user to select an option until they enter a valid input.
            validChoices = Arrays.asList("1", "2", "3", "4");
            choice = scanner.nextLine();
            if (validChoices.contains(choice)) {
                validate = true;
            } else {
                print("> Error: Enter a valid input.");
            }
        }

        switch (choice) {
            case "1" -> db.listMCQuestions();
            case "2" -> db.listSAQuestions();
            case "3" -> printByTopic(db);
            case "4" -> db.listAllQuestions();
        }
    }

    /**
     * Prints all questions related to a topic
     * @param db Instance of the DB class
     */
    private static void printByTopic(DB db) {
        print("----------------------------------------");
        print("Enter a topic:");
        for (String topic : db.getTopics())
            print("- " + topic);
        choice = scanner.nextLine();
        db.listTopicQuestions(choice);
    }

    private static void createQuiz() {
    }

    private static void generateQuiz() {
    }

    private static void editQuiz() {
    }

    private static void editQuestion() {
    }

    /**
     * Method to start adding questions to the database
     * @param db Instance of the DB class
     */

    public static void createQuestion(DB db) { // Method to start the question creation process
        System.out.println("What sort of question would you like to add?");
        System.out.println("[1] Multiple Choice");
        System.out.println("[2] Short Answer Question");
        validate = false;
        while (!validate) { // Asks the user to select an option until they enter a valid input.
            validChoices = Arrays.asList("1", "2");
            choice = scanner.nextLine();
            if (validChoices.contains(choice)) {
                validate = true;
            } else {
                print("> Error: Enter a valid input.");
            }
        }

        switch (choice) {
            case "1" -> createMulChoice(db);
            case "2" -> createShortAns(db);
        }
    }

    /**
     * Get's the chosen topic from the user
     * @param db Instance of the DB class
     * @return Returns a users chosen topic
     */
    public static String questionTopic(DB db){  // Gets the topic from the user for adding questions
        System.out.println("What topic will the question be?");
        ArrayList<String> topics = db.getTopics();
        int num =1;
        for (String topic: topics){  // Outputs list of questions
            System.out.println("Topic "+ "["+num+"]: " + topic);
            num+=1;
        }
        System.out.println("New topic"+num);
        Scanner input = new Scanner(System.in);
        int chosen = Integer.parseInt(input.nextLine());
        String topic = null;
        // Depending on the input, the user chooses either a predefined topic or makes a new one
        if (chosen<1 || chosen>num){
            System.out.println("Invalid input");
            createQuestion(db);
        }
        else if(chosen == num){
            System.out.println("Enter new topic name");
            topic = input.next();
        }
        else {
            topic = topics.get(chosen-1);
        }
        return topic;  // Returns result
    }

    /**
     * Method to create an instance of a Short Answer Question
     * @param db Instance of the DB class
     */
    public static void createShortAns(DB db){ // Method to add Short Answer Question
        Scanner input = new Scanner(System.in).useDelimiter("\n"); // User input scanner
        System.out.println("Enter title"); // Get details from user
        String title = input.nextLine();
        String topic = questionTopic(db);
        System.out.println("Enter example answer");
        String example = input.next();
        db.shortAnsQuestionSave(title, topic, example); // Pass through to DB manager
    }


    /**
     * Method to create an instance of a Multiple Choice Question
     * @param db Instance of the DB class
     */
    public static void createMulChoice(DB db) { // Method to create Multiple Choice question
        Scanner input = new Scanner(System.in).useDelimiter("\n");  // User input scanner
        System.out.println("Enter title");  // Get details from user
        String title = input.nextLine();
        String topic = questionTopic(db);
        System.out.println("Enter number of choices");
        int choice_num = 0;
        try {  // Try and catch to ensure users can't input strings into an int
            choice_num = Integer.parseInt(input.next());
        } catch (NumberFormatException exception) {
            System.out.println("Not a valid input, please re-enter your inputs");
            createMulChoice(db);
        }
        ArrayList<Choice> choices = new ArrayList<>();
        for (int i = 0; i < choice_num; i++) {
            System.out.println("Enter choice: " + (i + 1));
            Choice current = new Choice(input.next());
            choices.add(current);
        }
        System.out.println("Which choice is the answer");
        int answer = 0;
        try{
            answer = (Integer.parseInt(input.next())) - 1;
        }
        catch (NumberFormatException exception){
            System.out.println("Invalid input");
        }
        db.multipleChoiceQuestionSave(title, topic , answer, choices);
    }}
