package csc1035.project2;

import java.util.Arrays;

public class Mul_Choice extends Question{  // Subclass of Question

    public Mul_Choice(String topic, String title, int choice_num, int answer){  // Constructor
        super(title,topic);  // Gets title and topic from Question
        this.choices = new String[choice_num];
        this.answer = answer;
    }

    private String[] choices;  // Array containing choices
    private int answer;  // Answer is a number corresponding to an item is choices


    public String[] getChoices() {
        return choices;
    }  // Getters and setters

    public void setChoices(String[] choices) {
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
