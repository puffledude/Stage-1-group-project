package csc1035.project2;

public class Short_Ans extends Question{
    public Short_Ans(String title, String topic, String example){
        super(title,topic);
        this.example = example;
    }
    private String example;

    public String getExample() {
        return example;
    }

    public void setExample(String example) {
        this.example = example;
    }
}
