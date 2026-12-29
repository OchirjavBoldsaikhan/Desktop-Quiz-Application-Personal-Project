
package qsa.model;

import java.util.ArrayList;



public class Question {
    private Integer id;
    private String question;
    private Integer testid;
    private ArrayList<Answer> answerList;
    
   
    public Question(Integer id, String question, Integer testid) {
        this.id = id;
        this.question = question;
        this.testid = testid;
        answerList = new ArrayList<>();
        
    }
    
    public Answer getCorrectAnswer() {
        for (Answer a : answerList) {
            if ((int)a.getIsCorrect() == 1) {
                return a;
            }
        }
        return null;
    }
    
    public void addAnswer(Answer a) {
        answerList.add(a);
    }
    
    public ArrayList<Answer> getAnswerList() {
        return answerList;
    }
    
    public Integer getid() {
        return id;
    }
    
    public String getQuestion() {
        return question;
    }
    
    public Integer getTestid() {
        return testid;
    }
}
