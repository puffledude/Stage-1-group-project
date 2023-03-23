package csc1035.project2;

import org.hibernate.Session;
import org.junit.Test;

import junit.framework.TestCase;
public class DB extends DBTest {}
    public class DBTest extends TestCase {

        public void testShortAnsQuestionSave() {
            String title = "What is the Biggest continent?";
            String topic = "Geography";
            String answer = "Asia";

            // unable to call method
            shortAnsQuestionSave(title, topic, answer);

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
    }
