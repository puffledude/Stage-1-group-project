package csc1035.project2;

public class Choice {  // Choice class for multiple choice questions

    private String choice;  // Text of the choice

    public Choice(String choice){  // Constructor
        this.choice = choice;
    }

    public String getChoice() {
        return choice;
    }  // Getter and setter

    public void setChoice(String choice) {
        this.choice = choice;
    }

    @Override
    public String toString() {  // To string overide
        return "Choice{" +
                "choice='" + choice + '\'' +
                '}';
    }
}
