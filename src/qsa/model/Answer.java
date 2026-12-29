
package qsa.model;


public class Answer {
    private Integer id;
    private String answer;
    private Integer isCorrect; //db uses 1 and 0 to check if teacher account
    private Integer questionid;
    private String letter;
    
    public Answer(Integer id, String answer, Integer isCorrect, Integer questionid, String letter) {
        this.id = id;
        this.answer = answer;
        this.isCorrect = isCorrect;
        this.questionid = questionid;
        this.letter = letter;
    }
    
    
    //getter
    public Integer getid() {
        return id;
    }
    
    public String getAnswer() {
        return answer;
    }
    
    public Integer getIsCorrect() {
        return isCorrect;
    }
    
    public Integer getQuestionid() {
        return questionid;
    }
    
    public String getLetter() {
        return letter;
    }
}
