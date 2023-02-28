package csc1035.project2;

public class Mul_Choice extends Question{

    private String[] choices;

    public String[] getChoices() {
        return choices;
    }

    public void setChoices(String[] choices) {
        this.choices = choices;
    }

    public Mul_Choice(String topic, String title, int choice_num){
        super(title,topic);
        this.choices = new String[choice_num];

    }


}
