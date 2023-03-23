package csc1035.project2;

import org.hibernate.HibernateException;
import org.hibernate.Session;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.query.Query;
public class DB {  // Acts as a DB manager. Methods to access the database go here

    /**
     * Saves a Short Answer Question to the database
     * @param title Title of the Question. E.G "What is "2+2"
     * @param topic Topic of the question
     * @param answer Answer of the question
     */
    public void shortAnsQuestionSave(String title, String topic, String answer){
        Short_Ans question = new Short_Ans(title,topic,answer);  // Instantiate the object with details
        Session session = HibernateUtil.getSessionFactory().openSession();  // Save using hibernate
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            session.beginTransaction();
            session.save(question);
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

    /**
     * Saves a Multiple Choice Question to the database
     * @param title Title of the question
     * @param topic Topic of the question
     * @param answer Answer for the question
     * @param choices Choices of the multiple choice
     */
    public void multipleChoiceQuestionSave(String title, String topic, int answer, ArrayList<Choice> choices){ // Function for saving multiple choice questions
        Mul_Choice question = new Mul_Choice(title, topic, answer+1);
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            session.beginTransaction();
            for (Choice choice: choices) { //for loop for adding choices to the database
                question.getChoice().add(choice);
                session.save(choice);  // Saves choice to the database
            }
            session.save(question);  // Save the question to the database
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
    /**
     * Lists all the questions in the database
     */
    public void listAllQuizzes(){
        Session s = HibernateUtil.getSessionFactory().openSession();
        String hql = "FROM QUIZ";
        s.beginTransaction();
        Query query =  s.createQuery(hql);

        List<Quiz> results = query.list();
        s.getTransaction().commit();

        // Print results
        int index = 1;
        for (Quiz item : results) {
            System.out.println("[" + index + "] " + item);
            index++;
        }
        s.close();
    }

    public void listAllQuestions(){ // Function for listing all the questions to the user
        Session s = HibernateUtil.getSessionFactory().openSession();
        String hql = "FROM QUESTION";
        s.beginTransaction();
        Query query =  s.createQuery(hql);

        List<Question> results = query.list();
        s.getTransaction().commit();

        // Print results
        int index = 1;
        for (Question item : results) {
            System.out.println("[" + index + "] " + item.getTopic() + " | " + item.getTitle());
            index ++;
        }
        s.close();
    }

    /**
     * Lists all the Short Answer questions
     */
    public void listSAQuestions(){
        Session s = HibernateUtil.getSessionFactory().openSession();
        String hql = "FROM SAQUESTION";
        s.beginTransaction();
        Query query =  s.createQuery(hql);

        List<Question> results = query.list();
        s.getTransaction().commit();

        // Print results
        int index = 1;
        for (Question item : results) {
            System.out.println("[" + index + "] " + item.getTopic() + " | " + item.getTitle());
            index ++;
        }
        s.close();


    }

    /**
     * List all the Multiple choice questions
     */
    public void listMCQuestions(){
        Session s = HibernateUtil.getSessionFactory().openSession();
        String hql = "FROM MCQUESTION";
        s.beginTransaction();
        Query query =  s.createQuery(hql);

        List<Question> results = query.list();
        s.getTransaction().commit();

        // Print results
        int index = 1;
        for (Question item : results) {
            System.out.println("[" + index + "] " + item.getTopic() + " | " + item.getTitle());
            index ++;
        }
        s.close();

    }

    /**
     * Lists all questions from a given topic
     * @param theTopic THe topic given by the user
     */
    public void listTopicQuestions(String theTopic){
        Session s = HibernateUtil.getSessionFactory().openSession();
        String hql = "FROM QUESTION q where q.topic = '" + theTopic + "'";
        s.beginTransaction();
        Query query =  s.createQuery(hql);

        List<Question> results = query.list();
        s.getTransaction().commit();

        // Print results
        int index = 1;
        for (Question item : results) {
            System.out.println("[" + index + "] " + item.getTopic() + " | " + item.getTitle());
            index ++;
        }

        s.close();

    }


    /**
     * Gets an Arraylist of all the topics registered in the database
     * @return Returns an Array list of strings, each string being a topic of a question
     */
    public ArrayList<String> getTopics() {  // Gets the topics of all questions
        Session s = HibernateUtil.getSessionFactory().openSession();
        String hql = "FROM QUESTION";
        s.beginTransaction();
        Query query = s.createQuery(hql);  // Queries Database
        List<Question> results = query.list();
        s.getTransaction().commit();
        ArrayList<String> topics = new ArrayList<>();  // makes topics arraylist
        for (Question question: results){
            if (!topics.contains(question.getTopic())){  // If the topic is not already in the Arraylist, add it.
                topics.add(question.getTopic());
            }
        }
        s.close();
        return topics;  // Returns topics
    }

    /**
     * Function for getting all questions from the database for presenting to the user, editing, etc.
     *
     */
    public ArrayList<Question> getAllQuestions(){
        Session s = HibernateUtil.getSessionFactory().openSession();
        String hql = "FROM QUESTION";
        s.beginTransaction();
        Query query = s.createQuery(hql);  // Queries Database
        List<Question> results = query.list();
        s.getTransaction().commit();
        ArrayList<Question>  questions= new ArrayList<>(results);
        return questions;
    }
}
