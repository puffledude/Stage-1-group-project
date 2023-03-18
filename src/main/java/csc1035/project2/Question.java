package csc1035.project2;
import javax.persistence.*;

@Entity(name="QUESTION")
@Inheritance(strategy = InheritanceType.JOINED)
public class Question {  // Question Class


    public Question(String topic, String title){  // Constructor
        this.title = title;
        this.topic = topic;}
    @Column(name = "Topic")
    private String topic;  // Each question belongs to a topic
    @Column(name = "Title")
    private String title;  // Each question has a title

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "QuestID")
    private int QuestID;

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
    
    public Question getId() { //Ignore
    
    
    
    }
}

