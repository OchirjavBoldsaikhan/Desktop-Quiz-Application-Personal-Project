
package qsa.controllers;

import dao.QuestionDAO;
import java.util.ArrayList;
import qsa.gui.ViewStudentAnswers;
import qsa.model.Account;
import qsa.model.Answer;
import qsa.model.Question;
import qsa.model.StudentTest;
import qsa.model.StudentTestQuestions;

public class ViewStudentAnswersController {
    private ViewStudentAnswers view;
    private QuestionDAO dao;
    private ArrayList<StudentTestQuestions> responseList;
    private ArrayList<Question> questionList; //used to compute scores
    private StudentTest studentTest;
    private Account student;
    
    
    public ViewStudentAnswersController(ViewStudentAnswers view, Account student, StudentTest studentTest) {
        this.view = view;
        this.dao = new QuestionDAO();
        this.student = student;
        this.studentTest = studentTest;
        this.questionList = getQuestions();
        this.responseList = getStudentAnswers();
        
    }
    
    private ArrayList<StudentTestQuestions> getStudentAnswers() {
        return dao.getStudentAnswers(studentTest);
    }
    
    private ArrayList<Question> getQuestions() {
        return dao.getQuestions(studentTest.getTest());
    }
    
    //assume both are sorted
    public ArrayList<Integer> getScoreSummary() {
        int numCorrect = 0;
        int totalQuestions = questionList.size();
        Integer score = 0;
        
        //extracting answers
        ArrayList<Answer> correctAnswers = new ArrayList<>();
        for (Question q : questionList) {
            correctAnswers.add(q.getCorrectAnswer());
        }
        int i = 0;
        for (StudentTestQuestions sq : responseList) {
            sq.setIsCorrect(correctAnswers.get(i));
            boolean isCorrect = sq.isCorrect();
            if (isCorrect) {
                numCorrect ++;
            }
            i++;
        }
        score = (int)(Math.round((double)numCorrect/(double)totalQuestions*10000));
        
        ArrayList<Integer> summary = new ArrayList<>();
        summary.add(score);
        summary.add(numCorrect);
        summary.add(totalQuestions);
        return summary;
    }
    
    //display student answers
    public void displayStudentAnswers() {
        ArrayList<Answer> correctAnswers = new ArrayList<>();
        for (Question q : questionList) {
            correctAnswers.add(q.getCorrectAnswer());
        }
        int i = 0;
        for (StudentTestQuestions sq : responseList) {
            sq.setIsCorrect(correctAnswers.get(i));
            i++;
        }
        view.displayStudentAnswers(responseList);
    }
}
