package csc1035.project2;

import javax.persistence.*;
import java.util.ArrayList;

@Entity(name = "QUIZ")
public class Quiz {

    public Quiz(String topic){
        this.contents = new ArrayList<>();
        this.topic = topic;
    }

    private ArrayList<Question> contents;
    @Column(name = "Topic")
    private String topic;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "QuizID")
    private int QuizID;

    public Quiz() {

    }

    public ArrayList<Question> getContents() {
        return contents;
    }

    public void setContents(ArrayList<Question> contents) {
        this.contents = contents;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public Question getQuestion(int number){
        Question output = this.contents.get(number);
        return output;
    }

    public void setQuestion(int number, Question newQuestion){
        this.contents.set(number, newQuestion);
    }

    public void addQuestion(Question newQuestion){
        this.contents.add(newQuestion);
    }

}
