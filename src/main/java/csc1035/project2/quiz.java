package csc1035.project2;

import csc1035.project2.Question;

import java.util.ArrayList;


public class quiz{

    public quiz(String topic){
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
}
