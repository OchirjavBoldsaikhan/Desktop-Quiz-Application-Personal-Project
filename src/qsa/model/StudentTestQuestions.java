
package qsa.model;

public class StudentTestQuestions {
    
    private Answer chosenAnswer;
    private Question question;
    private boolean isCorrect;
    
    
    public StudentTestQuestions(Question question, Answer chosenAnswer) {
        this.question = question;
        this.chosenAnswer = chosenAnswer;
    }
    
    public void setIsCorrect(Answer correctAnswer) {
        isCorrect = chosenAnswer.getLetter().equals(correctAnswer.getLetter());
    }
    
    public boolean isCorrect() {
        return isCorrect;
    }
    
    public Answer getChosenAnswer() {
        return chosenAnswer;
    }
    
    public Question getQuestion() {
        return question;
    }
    
    public void setUserAnswer(Answer answer) {
        this.chosenAnswer = answer;
    }
}
