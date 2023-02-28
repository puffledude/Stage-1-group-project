package csc1035.project2;

public class Mul_Choice extends Question{

    private String[] choices;
    private int answer;


    public String[] getChoices() {
        return choices;
    }

    public void setChoices(String[] choices) {
        this.choices = choices;
    }

    public int getAnswer() {
        return answer;
    }

    public void setAnswer(int answer) {
        this.answer = answer;
    }

    public Mul_Choice(String topic, String title, int choice_num, int answer){
        super(title,topic);
        this.choices = new String[choice_num];
        this.answer = answer;
    }


}
