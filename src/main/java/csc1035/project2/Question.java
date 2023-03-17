package csc1035.project2;

public class Question {  // Question Class

    public Question(String topic, String title){  // Constructor
        this.title = title;
        this.topic = topic;}
    private String topic;  // Each question belongs to a topic
    private String title;  // Each question has a title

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

    public Question getId() {
    }
}
