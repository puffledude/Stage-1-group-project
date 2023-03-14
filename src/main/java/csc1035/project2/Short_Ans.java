package csc1035.project2;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@Entity(name = "SAQUESTION")
public class Short_Ans extends Question{
    public Short_Ans(String title, String topic, String example){
        super(title,topic);
        this.example = example;
    }
    @Column
    private String example;

    public Short_Ans() {

    }

    public String getExample() {
        return example;
    }

    public void setExample(String example) {
        this.example = example;
    }

    @Override
    public String toString() {
        return "ShortAns{" +
                "title='" + getTitle()+ '\'' +
                ", topic=" + getTopic() + '\'' +
                ", example=" + getExample() +
                '}';
    }
}

