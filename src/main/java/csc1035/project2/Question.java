package csc1035.project2;
import javax.persistence.*;
import java.util.ArrayList;
import java.util.Collection;
import java.io.Serializable;

@Entity(name="QUESTION")
@Inheritance(strategy = InheritanceType.JOINED)
public class Question implements Serializable{  // Question Class

    @Column(name = "Correct")
    private boolean correct;

    public Question(String title, String topic, boolean correct){  // Constructor
        this.title = title;
        this.topic = topic;
        this.correct = correct;
    }



    @Column(name = "Topic")
    private String topic;  // Each question belongs to a topic
    @Column(name = "Title")
    private String title;  // Each question has a title


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "QuestID")
    private int QuestID;

    @ManyToMany(mappedBy = "questions")
    private Collection<Quiz> quizzes = new ArrayList<Quiz>();

    public Question() {

    }

    public String getTopic() {
        return topic;
    }  // Getters and setters

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isCorrect() {
        return correct;
    }

    public void setCorrect(boolean correct) {
        this.correct = correct;
    }

    /*
    public Question getId() {
    }
     */
}
