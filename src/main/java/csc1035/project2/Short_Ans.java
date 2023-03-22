package csc1035.project2;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

import java.util.InputMismatchException;
import java.util.Objects;
import java.io.Serializable;


import static csc1035.project2.Interface.scanner;

@Entity(name = "SAQUESTION")
public class Short_Ans extends Question implements Serializable{
    public Short_Ans(String title, String topic, String answer){
        super(title,topic,false);
        this.answer = answer;
    }
    @Column
    private String answer;

    public Short_Ans() {

    }

    public String getAnswer() {
        return answer;
    }

    public void setExample(String example) {
        this.answer = answer;
    }

    @Override
    public String toString() {
        return "ShortAns{" +
                "title='" + getTitle()+ '\'' +
                ", topic=" + getTopic() +
                '}';
    }

    public void takeQuestion(){
        int n = 0;
        scanner.nextLine();
        System.out.println(getTitle());
        String givenAnswer = scanner.nextLine();
        System.out.println("Your answer is: " + givenAnswer);

        while(n==0) {

            System.out.println("The actual answer is: " + getAnswer());
            System.out.println("Did you get it right?" + '\n' +
                    "[1] - Yes" + '\n' +
                    "[2] - No" + '\n');
            String answered = scanner.nextLine();

                if (Objects.equals(answered, "1")) {
                    System.out.println("Good job");
                    this.setCorrect(true);
                    n = 1;
                }
                if (Objects.equals(answered, "2")) {
                    System.out.println("Unlucky");
                    this.setCorrect(false);
                    n = 1;
                } else {
                    System.out.println("Enter a valid input");

                }
            }


    }
}
