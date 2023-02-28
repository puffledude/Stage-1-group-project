package csc1035.project2;

public class Question {

    public Question(String topic, String title){
        this.title = title;
        this.topic = topic;}
    private String topic;
    private String title;

    public String getTopic() {
        return topic;
    }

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
