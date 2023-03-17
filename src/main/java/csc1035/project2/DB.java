package csc1035.project2;

import org.hibernate.HibernateException;
import org.hibernate.Session;

import java.util.ArrayList;

public class DB {  // Acts as a DB manager. Methods to access the database go here

    public void shortAnsQuestionSave(String title, String topic, String example){
        Short_Ans question = new Short_Ans(title,topic,example);  // Instantiate the object with details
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

    public void multipleChoiceQuestionSave(String title, String topic, int answer, ArrayList<Choice> choices){
        Mul_Choice question = new Mul_Choice(title, topic, answer,choices);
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

}
