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

    /**
     * Constructor for Question class
     * @param title String: Title of the question. E.G "What is 2+2"
     * @param topic String: Topic of the question.
     * @param correct Boolean: Has the question been answered correctly before.
     */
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

    /**
     * Get the topic of the question
     * @return Returns the topic
     */
    public String getTopic() {
        return topic;
    }  // Getters and setters

    /**
     * Sets the topic of the question
     * @param topic The new topic.
     */
    public void setTopic(String topic) {
        this.topic = topic;
    }

    /**
     * Gets the title of the question
     * @return Returns the title of the question
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the question
     * @param title THe new title of the question
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Returns if the question hasn't been answered correctly
     * @return Returns true if the answered correctly before.
     */
    public boolean isCorrect() {
        return correct;
    }

    /**
     * Sets the value of Correct
     * @param correct Boolean: New value of correct
     */
    public void setCorrect(boolean correct) {
        this.correct = correct;
    }

    /*
    public Question getId() {
    }
     */
}
