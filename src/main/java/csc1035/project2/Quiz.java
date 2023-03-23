package csc1035.project2;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Collection;

@Entity(name = "QUIZ")
public class Quiz {

    public Quiz(String title) {
        this.title = title;
    }

    @Column(name = "Title")
    private String title;

    @Column(name = "Percent")
    private float percent;



    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "QuizID")
    private int QuizID;

    @ManyToMany
    @JoinTable(
            name = "QUESTIONS_PER_QUIZ",
            joinColumns = { @JoinColumn(name = "QuizID") },
            inverseJoinColumns = { @JoinColumn(name = "QuestID") }
    )
    private Collection<Question> questions = new ArrayList<Question>();

    public Quiz() {

    }

    public Collection<Question> getQuestions() {
        return questions;
    }

    public void setQuestions(Collection<Question> questions) {
        this.questions = questions;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public float getPercent() {
        return percent;
    }

    public void setPercent(float percent) {
        this.percent = percent;
    }

    @Override
    public String toString() {  // toString override
        return "Quiz{" +
                "title='" + getTitle()+ '\'' +
                '}';
    }
}
