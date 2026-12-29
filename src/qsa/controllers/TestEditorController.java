
package qsa.controllers;

import qsa.gui.TestEditor;
import dao.QuestionDAO;
import qsa.model.Test;
import dao.TestDAO;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import qsa.gui.TeacherMenu;
import qsa.model.Answer;
import qsa.model.Question;

public class TestEditorController {
    private TestEditor view;
    private Test test;
    private TestDAO testDAO;
    private QuestionDAO questionDAO;
    private ArrayList<Question> questionList;

    public TestEditorController(TestEditor view, Test test) {
        this.view = view;
        this.test = test;
        this.testDAO = new TestDAO();
        this.questionDAO = new QuestionDAO();
    }

    public void saveEdits(int selectedindex, ArrayList<Answer> newAnsList, String question) {
        //logic to questions
        questionDAO.editQuestion(
                questionList,
                selectedindex, 
                newAnsList,
                question);
        questionList = questionDAO.getQuestions(test); 
    }
    
    public void updateTestName(String name) {
        try {
            test.setName(name);
            testDAO.updateTestName(test);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void createNewQuestion() {
        // Logic to create a new question and add it to the database
        questionDAO.newQuestion(test);
        questionList = questionDAO.getQuestions(test);
        view.updateQuestionList(questionList);
    }

    public void deleteQuestion(int selectedIndex, ArrayList<Question> questionList) {
        Question question = questionList.get(selectedIndex);
        questionDAO.deleteQuestion(question.getid());
        fetchQuestions();
    }
    
    public void finalizeTest() {
        try {
            if (questionList.isEmpty()) {
                JOptionPane.showMessageDialog(
                        null,
                        "Please add at least one question to finalize the test for students to take"
                );      
            } else {
                int option = JOptionPane.showConfirmDialog(
                        null, 
                        "Are you sure you want to finalize this test for students to take?", 
                        "Confirm Finalize", 
                        JOptionPane.YES_NO_OPTION, 
                        JOptionPane.QUESTION_MESSAGE);
                if (option == JOptionPane.YES_OPTION) {
                    testDAO.finalizeTest(test);
                    view.dispose();
                    TeacherMenu.display(view.getTeacher());
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void fetchQuestions() {
        questionList = questionDAO.getQuestions(test);
        view.updateQuestionList(questionList);
    }

    
    public ArrayList<Question> getQuestionList() {
        return questionList;
    }
}
