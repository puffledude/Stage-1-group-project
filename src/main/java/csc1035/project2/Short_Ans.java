package csc1035.project2;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

import static csc1035.project2.Interface.scanner;

@Entity(name = "SAQUESTION")
public class Short_Ans extends Question{
    public Short_Ans(String title, String topic, String example){
        super(title,topic,false);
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
                ", topic=" + getTopic() +
                '}';
    }

    public void takeQuestion(){
        System.out.println(getTitle());
        String answer= scanner.nextLine();
        System.out.println("Your answer is: " + answer);
        System.out.println("The actual right answer is: " + example);
        System.out.println("Did you get it right?" +
                "[1] - Yes" +
                "[2] - No");
        int correct = scanner.nextInt();
        if (correct == 1){
            System.out.println("Good job");
            this.setCorrect(true);
        }
        if(correct == 2){
            System.out.println("Unlucky");
        }
    }
}
