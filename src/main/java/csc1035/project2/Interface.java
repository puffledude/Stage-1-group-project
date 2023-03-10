package csc1035.project2;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import csc1035.project2.HibernateUtil;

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


            switch (choice) {
                //case "1" -> generateQuiz();
                //case "2" -> createQuiz();
                //case "3" -> editQuiz()
                case "4" -> createQuestion();
                //case "5" -> editQuestion()
                //case "6" -> listQuestions();
                //case "7" -> running = false;
            }

        }
        print("> Terminating program.");


    }
    public static void createQuestion(){
        /* Below is the code for adding a short answer question
        Please can you write a way of deciding what type of question the user wants (Short answer or multiple choice)
        Then can you add a way of getting the user input for the title, topic and example for a short answer question


        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            session.beginTransaction();
            Short_Ans q1 = new Short_Ans(title, topic,example );
            session.save(q1);
            session.getTransaction().commit();
            session.close();
            Interface.main(null);

        } catch (HibernateException e) {
            if (session!=null) session.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
        */





    }
}
