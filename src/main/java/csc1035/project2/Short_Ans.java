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
    /**
     * Constructor for the Short_Ans class
     * @param title String: Title of the question
     * @param topic String: Topic of the question
     * @param answer String: Answer of the question
     */
    public Short_Ans(String title, String topic, String answer){
        super(title,topic,false);
        this.answer = answer;
    }
    @Column
    private String answer;

    public Short_Ans() {

    }

    /**
     * Gets the Answer
     * @return Returns the answer
     */
    public String getAnswer() {
        return answer;
    }

    /**
     * Sets the answer
     * @param answer New input answer
     */
    public void setAnswer(String answer) {
        this.answer = answer;
    }

    /**
     * To String override method
     * @return Returns a string with the details of the object instance
     */
    @Override
    public String toString() {
        return "ShortAns{" +
                "title='" + getTitle()+ '\'' +
                ", topic=" + getTopic() +
                '}';
    }

    /**
     * Method to take the question
     */
    public void takeQuestion(){
        scanner.nextLine();
        System.out.println(getTitle());
        String givenAnswer = scanner.nextLine();
        System.out.println("Your answer is: " + givenAnswer);


            System.out.println("The actual answer is: " + getAnswer());
            System.out.println("Did you get it right?" + '\n' +
                    "[1] - Yes" + '\n' +
                    "[2] - No" + '\n');
            int answered = scanner.nextInt();

                if (answered==1) {
                    System.out.println("Good job");
                    this.setCorrect(true);

                }
                if (answered==2) {
                    System.out.println("Unlucky");
                    this.setCorrect(false);

                }
            }


    }

