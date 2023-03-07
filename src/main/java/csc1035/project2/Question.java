package csc1035.project2;

import com.sun.xml.bind.v2.model.core.ID;

import javax.persistence.*;

@Entity
@Table(name="QUESTION")
public class Question {  // Question Class

    public Question(String topic, String title){  // Constructor
        this.title = title;
        this.topic = topic;}
    @Column(name="Topic")
    private String topic;  // Each question belongs to a topic
    @Column(name = "Title")
    private String title;  // Each question has a title

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "ID")
    private int ID;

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
}
