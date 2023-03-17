package csc1035.project2;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class QuizSys {
    private Map<String, List<Question>> questionByTopic;


    public void addQuestion(Question question) {
        String topic = question.getTopic();
        if (!questionByTopic.containsKey(topic)) {
            questionByTopic.put(topic, new ArrayList<>());
        }
        List<Question> questions = questionByTopic.get(topic);
        questions.add(question);
    }
    
    
    Ishan
    public void updateQuestion(Question question) {
        ArrayList<Question> questions = new ArrayList<>();
        questionByTopic.get(question.getTopic());
        for (int i = 0; i < questions.size(); i++) {
            if (questions.get(i) == question.getId()) {
                questions.set(i, question);
                break;
            }
        }
    }
    public void deleteQuestion(Question question) {
        List<Question> questions = questionByTopic.get(question.getTopic());
        for (int i = 0; i < questions.size(); i++) {
            if (questions.get(i).getId() == question.getId()) {
                questions.remove(i);
                break;
            }
        }

    public List<Question> getQuestionByTopic(String topic){
        return questionsByTopic.get(Topic);
    }
    
    public List<Question> getQuestionByTopic(String topic) {
        return questionByTopic.get(topic);
    }
}
