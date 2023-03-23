package csc1035.project2;

import javax.persistence.*;
import java.util.*;
// Choice class for multiple choice questions.
// This is so that this can become a table in the database so it can be normalised

@Entity(name = "CHOICE")
public class Choice {

    @Column(name = "Text")
    private String choice;  // Text of the choice

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "ChoiceID")
    private int ChoiceID;

    @ManyToOne
    @JoinColumn()
    private Mul_Choice mul_choice;


    /**
     * Constructor for the choice class
     * @param choice String: Potential answer for a Multiple choice question
     */
    public Choice(String choice){  // Constructor
        this.choice = choice;
    }


    public Choice() {

    }

    public Mul_Choice getMul_choice() {
        return mul_choice;
    }

    public void setMul_choice(Mul_Choice mul_choice) {
        this.mul_choice = mul_choice;
    }

    /**
     * Gets the choice
     * @return Returns a string which contains the choice
     */
    public String getChoice() {
        return choice;
    }  // Getter and setter

    /**
     * Sets the choice
     * @param choice The new, updated choice
     */
    public void setChoice(String choice) {
        this.choice = choice;
    }


    /**
     * toString override
     * @return Returns a string with the details of the choice
     */
    @Override
    public String toString() {  // To string override
        return "Choice{" +
                "choice='" + choice + '\'' +
                '}';
    }
}
