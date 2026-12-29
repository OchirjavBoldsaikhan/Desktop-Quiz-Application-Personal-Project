
package qsa.controllers;


import dao.QuestionDAO;
import java.util.ArrayList;
import qsa.gui.TestMode;
import qsa.model.Question;
import qsa.model.StudentTest;
import qsa.model.StudentTestQuestions;

public class TestModeController {
    private TestMode view;
    private StudentTest test;
    private ArrayList<StudentTestQuestions> studentQuestions;
    private QuestionDAO dao; //records student responses
    
    public TestModeController(TestMode view, StudentTest test) {
        this.view = view;
        this.test = test;
        this.dao = new QuestionDAO();
        studentQuestions = dao.getStudentQuestions(test);
    }
    
    public ArrayList<StudentTestQuestions> loadQuestions() {
        return studentQuestions;
    }
    
    public void saveProgress(ArrayList<StudentTestQuestions> studentQuestions) {
        dao.saveProgress(test, studentQuestions);
    }
    
    public boolean sendTest(ArrayList<StudentTestQuestions> studentQuestions) {
        dao.saveProgress(test, studentQuestions);
        for (StudentTestQuestions sq : studentQuestions) {
            if (sq.getChosenAnswer() == null) {
                return false;
            }
        }
        dao.sendTest(test);
        return true;
    }
    
}
