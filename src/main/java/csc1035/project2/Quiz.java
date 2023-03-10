package csc1035.project2;

import java.util.ArrayList;


public class Quiz {

    public Quiz(String topic){
        this.contents = new ArrayList<>();
        this.topic = topic;
    }

    private ArrayList<Question> contents;
    private String topic;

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
