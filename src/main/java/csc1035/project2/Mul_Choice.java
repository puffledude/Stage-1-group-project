package csc1035.project2;

import javax.persistence.*;
import java.util.Arrays;
import java.util.*;
import java.io.Serializable;

import static csc1035.project2.Interface.scanner;

@Entity(name = "MCQUESTION")
public class Mul_Choice extends Question implements Serializable{  // Subclass of Question

    /**
     * Constructor of the Mul_Choice class. Used for Multiple choice questions
     * @param title String: Title of the question
     * @param topic String: Topic of the question
     * @param answer int: Correct choice of the question
     */
    public Mul_Choice(String title, String topic, int answer){  // Constructor
        super(title,topic,false);  // Gets title and topic from Question
        this.answer = answer;
    }


    @Column(name="Answer")
    private int answer;  // Answer is a number corresponding to an item is choices


    // mapped to menu, is not stored in database table
    @OneToMany
    @JoinTable(name = "CHOICE_PER_QUESTION", joinColumns = @JoinColumn(name = "QuestID"),
    inverseJoinColumns = @JoinColumn(name = "ChoiceID")
    )
    private Collection<Choice> choice = new ArrayList<Choice>();  // Collection of choices

    public Mul_Choice() {

    }

    /**
     * Returns the collection of all the choices
     * @return Collection of all the choices
     */
    public Collection<Choice> getChoice() {
        return choice;
    }

    /**
     * Set the choices
     * @param choice Collection of choices
     */
    public void setChoice(Collection<Choice> choice) {
        this.choice = choice;
    }

    /**
     * Gets the number of the answer from the question
     * @return Int: gets the number of the answer from the question
     */
    public int getAnswer() {
        return answer;
    }

    /**
     * Sets the number for the answer
     * @param answer Integer input for the correct answer
     */
    public void setAnswer(int answer) {
        this.answer = answer;
    }

    /**
     * ToString Override
     * @return Returns a string with all the details of object
     */
    @Override
    public String toString() {  // toString override
        return "Mul_Choice{" +
                "title='" + getTitle()+ '\'' +
                ", topic=" + getTopic() + '\'' +
                ", answer=" + getAnswer() + '\'' +
                '}';
    }

    /**
     * Method to allow the user to take the question.
     */
    public void takeQuestion(){
        System.out.println(getTitle());
        int n = 1;
        for (Choice c : getChoice()){
            System.out.println("[" + n + "] " + c.getChoice());
            n += 1;
        }
        System.out.println("What is the answer: ");
        int givenAnswer = scanner.nextInt();
        if (givenAnswer == this.getAnswer()){
            System.out.println("Good job");
            this.setCorrect(true);
        }else{
            System.out.println("Unlucky, the answer was " + this.getAnswer());
            this.setCorrect(false);
        }
    }
}