package csc1035.project2;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import java.util.Arrays;
@Entity(name = "MCQUESTION")
public class Mul_Choice extends Question{  // Subclass of Question

    public Mul_Choice(String topic, String title, int choice_num, int answer){  // Constructor
        super(title,topic);  // Gets title and topic from Question
        this.choices = new Choice[choice_num];
        this.answer = answer;
    }


    private Choice[] choices;  // Array containing choices
    @Column(name="Answer")
    private int answer;  // Answer is a number corresponding to an item is choices

    public Mul_Choice() {

    }


    public Choice[] getChoices() {
        return choices;
    }  // Getters and setters

    public void setChoices(Choice[] choices) {
        this.choices = choices;
    }

    public int getAnswer() {
        return answer;
    }

    public void setAnswer(int answer) {
        this.answer = answer;
    }

    @Override
    public String toString() {  // toString override
        return "Mul_Choice{" +
                "choices=" + Arrays.toString(choices) +
                ", answer=" + answer +
                '}';
    }
}
