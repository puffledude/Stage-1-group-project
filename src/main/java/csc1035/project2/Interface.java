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
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        boolean validate = false;
        String choice = "";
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

            while (!validate) { // Asks the user to select an option until they enter a valid input.
                List<String> validChoices = Arrays.asList("1", "2", "3", "4", "5", "6", "7");
                choice = scanner.nextLine();
                if (validChoices.contains(choice)) {
                    validate = true;
                } else {
                    print("> Error: Enter a valid input.");
                }
            }

            //Change this to correct numbers
            switch (choice) {
                //case "1" -> generateQuiz();
                case "2" -> createQuiz();
                //case "3" -> editQuiz()
                case "4" -> createQuestion(db);
                //case "5" -> editQuestion()
                case "6" -> listQuestions();
                case "7" -> running = false;
            }

        }
        print("> Terminating program.");
    }
    public static void createQuestion(DB db) {  // Method to start the question creation process
        System.out.println("What sort of question would you like to add?");
        System.out.println("[1] Multiple Choice");
        System.out.println("[2] Short Answer Question");
        Scanner input = new Scanner(System.in);
        switch (input.nextLine()){
            case "1" -> createMulChoice(db);
            case "2" -> createShortAns(db);
        }
    }
    public static void createShortAns(DB db){  // Method to add Short Answer Question

        Scanner input = new Scanner(System.in).useDelimiter("\n");  // User input scanner
        System.out.println("Enter title");  // Get details from user
        String title = input.nextLine();
        System.out.println("Enter topic");
        String topic = input.next();
        System.out.println("Enter example answer");
        String example = input.next();
        db.shortAnsQuestionSave(title,topic,example);  // Pass through to DB manager
    }

    public static void createMulChoice(DB db){         // Method to create Multiple Choice question
        Scanner input = new Scanner(System.in).useDelimiter("\n");  // User input scanner
        System.out.println("Enter title");  // Get details from user
        String title = input.nextLine();
        System.out.println("Enter topic");
        String topic = input.next();
        System.out.println("Enter number of choices");
        int choice_num=0;
        try{  // Try and catch to ensure users can't input strings into an int
            choice_num = Integer.parseInt(input.next());
        }
        catch (NumberFormatException exception){
            System.out.println("Not a valid input, please re-enter your inputs");
            createMulChoice(db);
        }
        ArrayList<Choice> choices = new ArrayList<>();
        for(int i=0; i<choice_num; i++){
            System.out.println("Enter choice: "+ (i+1));
            Choice current = new Choice(input.next());
            choices.add(current);
        }
        System.out.println("Which choice is the answer");
        int answer = (Integer.parseInt(input.next())) -1;
        db.multipleChoiceQuestionSave(title, topic, answer, choices);
    }

    public static void createQuiz() {
        /*Create a quiz object
          List all the questions and let the user select
          But for now you can just hard code stuff
          Then essentially just copy the code from making a multiple choice question and you should be calm
          * */
        }
        public static void listQuestions () {
        /* Below is the code to print all of the questions in the list
        Please add a menu asking if they want to see every question, every MC question, every SA question or all of a given topic

        Session s = HibernateUtil.getSessionFactory().openSession();

        // Get all items FROM ITEM table
        String hql = "FROM QUESTION";

        s.beginTransaction();

        // Perform query
        Query query =  s.createQuery(hql);

        // Get results
        List<Question> results = query.list();

        s.getTransaction().commit();

        // Print results
        for (Question item : results) {
            System.out.println(item);
        }
        s.close();
        Interface.main(null);

    }


    //Here is the code to list all short answer questions
        Session s = HibernateUtil.getSessionFactory().openSession();

        // Get all items FROM ITEM table
        String hql = "FROM SAQUESTION";

        s.beginTransaction();

        // Perform query
        Query query =  s.createQuery(hql);

        // Get results
        List<Question> results = query.list();

        s.getTransaction().commit();

        // Print results
        for (Question item : results) {
            System.out.println(item);
        }
        s.close();
        Interface.main(null);

        //Here is the code to list all multiple choice questions
        Session s = HibernateUtil.getSessionFactory().openSession();

        // Get all items FROM ITEM table
        String hql = "FROM MCQUESTION";

        s.beginTransaction();

        // Perform query
        Query query =  s.createQuery(hql);

        // Get results
        List<Question> results = query.list();

        s.getTransaction().commit();

        // Print results
        for (Question item : results) {
            System.out.println(item);
        }
        s.close();
        Interface.main(null);

            //Here is the code to list all questions of a specific topic
            Session s = HibernateUtil.getSessionFactory().openSession();

            // Get all items FROM ITEM table
        String hql = "FROM QUESTION q where q.topic = 'topic'";

            s.beginTransaction();

            // Perform query
            Query query =  s.createQuery(hql);

            // Get results
            List results = query.list();

            s.getTransaction().commit();

            // Print results
            for (Object item : results) {
                System.out.println(item);
            }
            s.close();
            Interface.main(null); }

         */


        }
}