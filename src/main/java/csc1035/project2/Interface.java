package csc1035.project2;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.hibernate.transform.Transformers;
import csc1035.project2.Question;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import javax.persistence.criteria.CriteriaBuilder;
import java.io.IOException;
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
            print("[7] Output all questions to file");
            print("[8] Exit");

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
                case "1" -> generateQuiz(db);
                case "2" -> createQuiz(db);
                case "3" -> editQuiz();
                case "4" -> createQuestion(db);
                case "5" -> editQuestion();
                case "6" -> listQuestions(db);
                case "7" -> fileOut(db);
                case "8" -> running=false;
            }

        }
        print("> Terminating program.");
    }

    /**
     * Method to list all questions in the database
     * @param db Instance of the DB class
     */
    private static void listQuestions(DB db) { // Function to list questions to the user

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

        switch (choice) { // Switch case for the choices the user may choose
            case "1" -> {
                db.listMCQuestions();
                Interface.main(null);
            }
            case "2" -> {
                db.listSAQuestions();
                Interface.main(null);
            }
            case "3" -> {
                printByTopic(db);
                Interface.main(null);
            }
            case "4" -> {
                db.listAllQuestions();
                Interface.main(null);
            }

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

    private static void createQuiz(DB db) { // Function for creating Quiz
        print("----------------------------------------");
        print("What type of quiz do you want to make?:");
        print("[1] Custom Quiz");
        print("[2] Randomly generated");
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
        switch (choice) { // Switch case for the type of quiz the user wants to create
            case "1" -> {
                Session session = HibernateUtil.getSessionFactory().openSession();
                try {
                    int n = 0;
                    session = HibernateUtil.getSessionFactory().openSession();
                    session.beginTransaction();
                    System.out.println("What is the title for this quiz: ");
                    String title = scanner.nextLine();
                    Quiz quiz = new Quiz(title);
                    while (n == 0) { // Loop for the number of questions
                        db.listAllQuestions();
                        print("Input the number of the question or input 0 to cancel");
                        int questionWanted = scanner.nextInt();
                        if (questionWanted == 0) {
                            n = 1;
                        } else {
                            List questions = session.createQuery("FROM QUESTION").list();
                            Question chosenQuestion = (Question) questions.get(questionWanted - 1);
                            session.save(quiz);
                            quiz.getQuestions().add(chosenQuestion);

                        }

                    }

                    session.getTransaction().commit();
                    session.close();
                    Interface.main(null);

                } catch (HibernateException e) {
                    if (session != null) session.getTransaction().rollback();
                    e.printStackTrace();
                } finally {
                    session.close();
                }
            }
            case "2" -> { // Case 2 being a randomly generated quiz with a random amount of questions
                int numQuestions = questionTypeWanted();
                switch (numQuestions){
                    case 1 -> {
                        int specTopic = questionTopicWanted();
                        switch (specTopic){
                            case 2 -> {
                                int incQuestions = incorrectQuestionsWanted();
                                switch  (incQuestions){
                                    case 1 -> {
                                        Session session = HibernateUtil.getSessionFactory().openSession();
                                        session = HibernateUtil.getSessionFactory().openSession();
                                        session.beginTransaction();
                                        List questions = session.createQuery("FROM MCQUESTION m WHERE m.correct = false ").list();
                                        int numOfQuestions = questionAmountWanted(questions);
                                        scanner.nextLine();
                                        print("What is the title of this quiz?");
                                        String title = scanner.nextLine();
                                        Quiz quiz = new Quiz(title);
                                        createRandomQuiz(numOfQuestions, questions, quiz, session);
                                    }

                                    case 2 -> {
                                        Session session = HibernateUtil.getSessionFactory().openSession();
                                        session = HibernateUtil.getSessionFactory().openSession();
                                        session.beginTransaction();
                                        List questions = session.createQuery("FROM MCQUESTION m").list();
                                        int numOfQuestions = questionAmountWanted(questions);
                                        scanner.nextLine();
                                        print("What is the title of this quiz?");
                                        String title = scanner.nextLine();
                                        Quiz quiz = new Quiz(title);
                                        createRandomQuiz(numOfQuestions, questions, quiz, session);
                                    }
                                }
                            }
                            case 1 -> {
                                String questionTopic = specificQuestionTopicWanted(db);
                                int incQuestions = incorrectQuestionsWanted();
                                switch (incQuestions){
                                    case 1 -> {
                                        Session session = HibernateUtil.getSessionFactory().openSession();
                                        session = HibernateUtil.getSessionFactory().openSession();
                                        session.beginTransaction();
                                        List questions = session.createQuery("FROM MCQUESTION m WHERE m.correct = false AND m.topic ='" + questionTopic + "'").list();
                                        int numOfQuestions = questionAmountWanted(questions);
                                        scanner.nextLine();
                                        print("What is the title of this quiz?");
                                        String title = scanner.nextLine();
                                        Quiz quiz = new Quiz(title);
                                        createRandomQuiz(numOfQuestions, questions, quiz, session);

                                    }
                                    case 2 -> {
                                        Session session = HibernateUtil.getSessionFactory().openSession();
                                        session = HibernateUtil.getSessionFactory().openSession();
                                        session.beginTransaction();
                                        List questions = session.createQuery("FROM MCQUESTION m WHERE m.topic ='" + questionTopic + "'").list();
                                        int numOfQuestions = questionAmountWanted(questions);
                                        scanner.nextLine();
                                        print("What is the title of this quiz?");
                                        String title = scanner.nextLine();
                                        Quiz quiz = new Quiz(title);
                                        createRandomQuiz(numOfQuestions, questions, quiz, session);
                                    }
                                }


                            }
                        }
                    }
                    case 2 -> {
                        int specTopic = questionTopicWanted();
                        switch (specTopic) {
                            case 2 -> {
                                int incQuestions = incorrectQuestionsWanted();
                                switch (incQuestions) {
                                    case 1 -> {
                                        Session session = HibernateUtil.getSessionFactory().openSession();
                                        session = HibernateUtil.getSessionFactory().openSession();
                                        session.beginTransaction();
                                        List questions = session.createQuery("FROM SAQUESTION s WHERE s.correct = false ").list();
                                        int numOfQuestions = questionAmountWanted(questions);
                                        scanner.nextLine();
                                        print("What is the title of this quiz?");
                                        String title = scanner.nextLine();
                                        Quiz quiz = new Quiz(title);
                                        createRandomQuiz(numOfQuestions, questions, quiz, session);
                                    }
                                    case 2 -> {
                                        Session session = HibernateUtil.getSessionFactory().openSession();
                                        session = HibernateUtil.getSessionFactory().openSession();
                                        session.beginTransaction();
                                        List questions = session.createQuery("FROM SAQUESTION s").list();
                                        int numOfQuestions = questionAmountWanted(questions);
                                        scanner.nextLine();
                                        print("What is the title of this quiz?");
                                        String title = scanner.nextLine();
                                        Quiz quiz = new Quiz(title);
                                        createRandomQuiz(numOfQuestions, questions, quiz, session);
                                    }
                                }
                            }
                            case 1 -> {
                                String questionTopic = specificQuestionTopicWanted(db);
                                int incQuestions = incorrectQuestionsWanted();
                                switch (incQuestions) {
                                    case 1 -> {
                                        Session session = HibernateUtil.getSessionFactory().openSession();
                                        session = HibernateUtil.getSessionFactory().openSession();
                                        session.beginTransaction();
                                        List questions = session.createQuery("FROM SAQUESTION s WHERE s.correct = false AND s.topic ='" + questionTopic + "'").list();
                                        int numOfQuestions = questionAmountWanted(questions);
                                        scanner.nextLine();
                                        print("What is the title of this quiz?");
                                        String title = scanner.nextLine();
                                        Quiz quiz = new Quiz(title);
                                        createRandomQuiz(numOfQuestions, questions, quiz, session);
                                    }
                                    case 2 -> {
                                        Session session = HibernateUtil.getSessionFactory().openSession();
                                        session = HibernateUtil.getSessionFactory().openSession();
                                        session.beginTransaction();
                                        List questions = session.createQuery("FROM SAQUESTION s WHERE s.topic ='" + questionTopic + "'").list();
                                        int numOfQuestions = questionAmountWanted(questions);
                                        scanner.nextLine();
                                        print("What is the title of this quiz?");
                                        String title = scanner.nextLine();
                                        Quiz quiz = new Quiz(title);
                                        createRandomQuiz(numOfQuestions, questions, quiz, session);
                                    }
                                }
                            }
                        }
                    }
                    case 3 -> {
                        int specTopic = questionTopicWanted();
                        switch (specTopic) {
                            case 2 -> {
                                int incQuestions = incorrectQuestionsWanted();
                                switch (incQuestions) {
                                    case 1 -> {
                                        Session session = HibernateUtil.getSessionFactory().openSession();
                                        session = HibernateUtil.getSessionFactory().openSession();
                                        session.beginTransaction();
                                        List questions = session.createQuery("FROM QUESTION q WHERE q.correct = false ").list();
                                        int numOfQuestions = questionAmountWanted(questions);
                                        scanner.nextLine();
                                        print("What is the title of this quiz?");
                                        String title = scanner.nextLine();
                                        Quiz quiz = new Quiz(title);
                                        createRandomQuiz(numOfQuestions, questions, quiz, session);
                                    }
                                    case 2 -> {
                                        Session session = HibernateUtil.getSessionFactory().openSession();
                                        session = HibernateUtil.getSessionFactory().openSession();
                                        session.beginTransaction();
                                        List questions = session.createQuery("FROM QUESTION q").list();
                                        int numOfQuestions = questionAmountWanted(questions);
                                        scanner.nextLine();
                                        print("What is the title of this quiz?");
                                        String title = scanner.nextLine();
                                        Quiz quiz = new Quiz(title);
                                        createRandomQuiz(numOfQuestions, questions, quiz, session);
                                    }
                                }
                            }
                            case 1 -> {
                                String questionTopic = specificQuestionTopicWanted(db);
                                int incQuestions = incorrectQuestionsWanted();
                                switch (incQuestions) {
                                    case 1 -> {
                                        Session session = HibernateUtil.getSessionFactory().openSession();
                                        session = HibernateUtil.getSessionFactory().openSession();
                                        session.beginTransaction();
                                        List questions = session.createQuery("FROM QUESTION q WHERE q.correct = false AND q.topic ='" + questionTopic + "'").list();
                                        int numOfQuestions = questionAmountWanted(questions);
                                        scanner.nextLine();
                                        print("What is the title of this quiz?");
                                        String title = scanner.nextLine();
                                        Quiz quiz = new Quiz(title);
                                        createRandomQuiz(numOfQuestions, questions, quiz, session);
                                    }
                                    case 2 -> {
                                        Session session = HibernateUtil.getSessionFactory().openSession();
                                        session = HibernateUtil.getSessionFactory().openSession();
                                        session.beginTransaction();
                                        List questions = session.createQuery("FROM QUESTION q WHERE q.topic ='" + questionTopic + "'").list();
                                        int numOfQuestions = questionAmountWanted(questions);
                                        scanner.nextLine();
                                        print("What is the title of this quiz?");
                                        String title = scanner.nextLine();
                                        Quiz quiz = new Quiz(title);
                                        createRandomQuiz(numOfQuestions, questions, quiz, session);
                                    }
                                }
                            }
                        }

                        }
                    default -> {
                        print("Invalid option");
                    }
                }
            }
        }
    }

    public static int questionTypeWanted(){
        print("What question type(s) do you want?" +'\n'
                + "[1] Multiple Choice" + '\n' +
                "[2] Short Answer" + '\n' +
                "[3] Both");
        int numQuestions = scanner.nextInt();
        return numQuestions;
    }

    public static int questionTopicWanted(){
        scanner.nextLine();
        print("Do you only want questions of a specific topic?: "+ '\n' +
                "[1] Yes" + '\n' + "[2] No");
        int specTopic = scanner.nextInt();
        return specTopic;
    }

    public static String specificQuestionTopicWanted(DB db){
        scanner.nextLine();
        String specTopic = questionTopic(db);
        return specTopic;
    }


    public static int incorrectQuestionsWanted(){
        print("Do you want only incorrect questions? "+ '\n' +
                "[1] Yes" + '\n' + "[2] No");
        int incQuestions = scanner.nextInt();
        return incQuestions;
    }

    public static int questionAmountWanted(List questions){
        print("How many questions do you want? Maximum of:" + questions.size());
        int numOfQuestions = scanner.nextInt();
        return numOfQuestions;
    }

    public static void createRandomQuiz(int numOfQuestions, List questions, Quiz quiz, Session session){
        int n = 0;
        List alreadyUsed = new ArrayList();
        while (n < numOfQuestions) {
            int min = 1;
            int max = questions.size() + 1;
            Random random = new Random();
            int randNum = random.nextInt(max - min) + min;
            if (alreadyUsed.contains(randNum)){

            }else{
                Question chosenQuestion = (Question) questions.get(randNum - 1);
                session.save(quiz);
                quiz.getQuestions().add(chosenQuestion);
                alreadyUsed.add(randNum);
                n += 1;
            }

        }
        session.getTransaction().commit();
        session.close();
        Interface.main(null);
    }



    private static void generateQuiz(DB db) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        db.listAllQuizzes();
        print("Input the number of the quiz");
        int questionWanted = scanner.nextInt();
        List quizzes= session.createQuery("FROM QUIZ").list();
        Quiz chosenQuiz = (Quiz) quizzes.get(questionWanted - 1);
        Collection<Question> questions = chosenQuiz.getQuestions();
        for (Question q: questions) {
            if (q instanceof Short_Ans){
                ((Short_Ans) q).takeQuestion();
            }
            if (q instanceof Mul_Choice)
                ((Mul_Choice) q).takeQuestion();
        }
        float counter = 0;
        float correct = 0;
        for (Question q: questions){
            counter ++;
            if (q.isCorrect()){
                correct ++;
            }
        }
        float finalPercentage = (correct/counter)*100;

        System.out.println("QUIZ REPORT - " + chosenQuiz.getTitle());
        int n = 1;
        for (Question q: questions) {
            System.out.println("Question [" + n + "] " + q.getTitle());
            if (q.isCorrect()) {
                System.out.println("Result: Correct");
            } else {
                System.out.println("Result: Incorrect");
            }
            n += 1;
        }
        print("Quiz percentage: " + finalPercentage + "%");
        chosenQuiz.setPercent(finalPercentage);
        session.getTransaction().commit();
        session.close();
        Interface.main(null);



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

    public static String questionTopic(DB db) {  // Gets the topic from the user for adding questions

        System.out.println("Enter a topic from the list, or enter a new one:");
        int index = 1;
        for (String topic : db.getTopics()) {
            print("[" + index + "] " + topic.toUpperCase());
            index++;
        }
        System.out.println("[" + index + "] "+ "New Topic");
        int num =0;
        String choice = null;
        try{
            num = Integer.parseInt(scanner.nextLine());
        }
        catch (NumberFormatException exception){
            System.out.println("Invalid input");
            choice = questionTopic(db);
        }
        if (num <= 0 || num> index){
            System.out.println("Invalid input");
            choice = questionTopic(db);
        }
        else if (num < index){
            choice = db.getTopics().get(num-1);
        }
        else{
            System.out.println("Enter new Topic");
            choice = scanner.next();
        }
        return choice;  // Returns result
    }

    /**
     * Method to create a Short Answer Question
     * @param db Instance of the DB class
     */

    public static void createShortAns(DB db) { // Method to add Short Answer Question
        Scanner input = new Scanner(System.in).useDelimiter("\n"); // User input scanner
        System.out.println("Enter the title:"); // Get details from user
        String title = input.nextLine();
        String topic = questionTopic(db);
        System.out.println("Enter example answer:");
        String example = input.next();
        db.shortAnsQuestionSave(title, topic, example); // Pass through to DB manager
        System.out.println("Enter answer");
        String answer = input.next();
        db.shortAnsQuestionSave(title, topic, answer); // Pass through to DB manager
    }


    /**
     * Method to create an instance of a Multiple Choice Question
     * @param db Instance of the DB class
     */
    public static void createMulChoice(DB db) { // Method to create Multiple Choice question
        Scanner input = new Scanner(System.in).useDelimiter("\n");  // User input scanner
        System.out.println("Enter title:");  // Get details from user
        String title = input.nextLine();
        String topic = questionTopic(db);
        System.out.println("Enter number of answers:");
        int choice_num = 0;
        try {  // Try and catch to ensure users can't input strings into an int
            choice_num = Integer.parseInt(input.next());
        } catch (NumberFormatException exception) {
            System.out.println("> Error: Enter a valid input.");
            createMulChoice(db);
        }
        ArrayList<Choice> choices = new ArrayList<>();
        for (int i = 0; i < choice_num; i++) {
            System.out.println("Enter answer " + (i + 1) + ":");
            Choice current = new Choice(input.next());
            choices.add(current);
        }
        System.out.println("Enter correct answer number:");
        int answer = 0;
        try {
            answer = (Integer.parseInt(input.next())) - 1;
        } catch (NumberFormatException exception) {

            System.out.println("> Error: Enter a valid input.");
        }
        db.multipleChoiceQuestionSave(title, topic, answer, choices);
    }

    /**
     * Method to output all the questions to a file
     * Code inspired by this tutorial: <a href="https://examples.javacodegeeks.com/java-development/core-java/io/fileoutputstream/how-to-write-an-object-to-file-in-java/">...</a>
     * @param db Instance of the DB class
     */
    public static void fileOut(DB db){ // Adapted from this tutorial: https://examples.javacodegeeks.com/java-development/core-java/io/fileoutputstream/how-to-write-an-object-to-file-in-java
        try{
            File output = new File("output.txt");  // Creates a new file called output.txt
            if (output.createNewFile()){  // If successful, move on
                System.out.println("New file created");
                try{
                    FileOutputStream outputting = new FileOutputStream("output.txt");
                    ObjectOutputStream objectOut = new ObjectOutputStream(outputting);
                    objectOut.writeObject(db.getAllQuestions()); // Serializes list of questions and writes them to file.
                    objectOut.close();  // Closes connection
                    System.out.println("Written to file successfully");
                }
                catch (Exception exception){  // Error catching
                    System.out.println("An error occurred.");
                }
            }
            else {  // If the file already exists, prompt user to remove it
                System.out.println("File already exists. Please remove previous output");
            }
        }
        catch (IOException exception){  // Catch potential IO exceptions
            System.out.println("An error occurred");
        }

    }
}

