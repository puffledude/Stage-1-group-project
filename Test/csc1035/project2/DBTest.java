package csc1035.project2;


import java.rmi.server.RemoteServer;
import java.util.ArrayList;

import org.hibernate.Session;


import junit.framework.TestCase;
import org.junit.Assert;

//public class DB extends DBTest {}
public class DBTest extends TestCase {

    public void testShortAnsQuestionSave() {
        String title = "What is the Biggest continent?";
        String topic = "Geography";
        String answer = "Asia";

        DB db = new DB();


        db.shortAnsQuestionSave(title, topic, answer);


        // Verifies that the question was saved in the database
        Session session = HibernateUtil.getSessionFactory().openSession();
        Short_Ans question = session.createQuery("from Short_Ans where title=:title", Short_Ans.class)
                .setParameter("title", title)
                .uniqueResult();
        session.close();
        assertNotNull(question);  // Verifies that the question exists in the database
        assertEquals(title, question.getTitle());  // Verifies that the question has the correct title
        assertEquals(topic, question.getTopic());  // Verifies that the question has the correct topic
        assertEquals(answer, question.getAnswer());  // Verifies that the question has the correct answer
    }

    public void testMultipleChoiceQuestionSave() {// Test case to check if the method saves a
        // multiple-choice question correctly
        String title = "What is the capital of France?";
        String topic = "Geography";
        int answer = 2;
        ArrayList<Choice> choices = new ArrayList<Choice>();
        Choice choice1 = new Choice("Paris", true);
        Choice choice2 = new Choice("London", false);
        Choice choice3 = new Choice("Berlin", false);
        Choice choice4 = new Choice("Madrid", false);
        choices.add(choice1);
        choices.add(choice2);
        choices.add(choice3);
        choices.add(choice4);


        new DB();
        DB.multipleChoiceQuestionSave(title, topic, answer, choices);

        // Should Assert that the question is saved correctly in the database
        // Implements a method to retrieve the question from the database and compare it with the input values
        // Asserts that the question is saved with the correct choices and correct answer
    }

    public void testListAllQuizzes() {
        Quiz quiz1 = new Quiz("Quiz 1");
        Quiz quiz2 = new Quiz("Quiz 2");

        // Save quizzes to database
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.save(quiz1);
        session.save(quiz2);
        session.getTransaction().commit();

        // Call method to list all quizzes
        new DB();
        DB.listAllQuizzes();

        // Hopefully Verifies that quizzes were printed to console
        RemoteServer systemOutRule;
        String consoleOutput = systemOutRule.getLog();
        Assert Assert;
        Assert.assertTrue(consoleOutput.contains("[1] Quiz 1"));
        Assert.assertTrue(consoleOutput.contains("[2] Quiz 2"));

        // Clean up
        session.beginTransaction();
        session.delete(quiz1);
        session.delete(quiz2);
        session.getTransaction().commit();
        session.close();
    }
}

    }
}
    }
}



