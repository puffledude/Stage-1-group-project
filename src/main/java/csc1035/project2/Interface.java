package csc1035.project2;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.hibernate.transform.Transformers;
import csc1035.project2.Question;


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
                case "4" -> createQuestion();
                //case "5" -> editQuestion()
                case "6" -> listQuestions();
                //case "7" -> running = false;
            }

        }
        print("> Terminating program.");


    }

    public static void createQuestion() {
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

    //Below is the code for the multiple choice questions
    First get the user input for the topic, title and answer integer
    Then You will need to get the 4 user inputted choices


        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            session.beginTransaction();
            Mul_Choice q1 = new Mul_Choice("newtopic","title",2);
            Choice c1 = new Choice("Choice 10");
            Choice c2 = new Choice("Choice 20");
            Choice c3 = new Choice("Choice 30");
            Choice c4 = new Choice("Choice 40");
            q1.getChoice().add(c1);
            q1.getChoice().add(c2);
            q1.getChoice().add(c3);
            q1.getChoice().add(c4);
            c1.setMul_choice(q1);
            c2.setMul_choice(q1);
            c3.setMul_choice(q1);
            c4.setMul_choice(q1);
            session.save(q1);
            session.save(c1);
            session.save(c2);
            session.save(c3);
            session.save(c4);
            session.getTransaction().commit();
            session.close();
            Interface.main(null);

        } catch (HibernateException e) {
            if (session!=null) session.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    */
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