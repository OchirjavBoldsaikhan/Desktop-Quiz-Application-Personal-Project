
package qsa.controllers;

import java.sql.SQLException;
import java.util.ArrayList;
import qsa.gui.TeacherMenu;
import qsa.model.Test;
import dao.TestDAO;

public class TeacherMenuController {

    private TeacherMenu view;  
    private TestDAO testDAO;   
    
    private ArrayList<Test> unfinishedTests;
    private ArrayList<Test> finishedTests;
    

    public TeacherMenuController(TeacherMenu view) {
        this.view = view;
        this.testDAO = new TestDAO();
    }

    // Load teacher's tests and update the view
    public void loadTeacherTests(Integer teacherId) {
        try {
            unfinishedTests = new ArrayList<>(); //tests still being edited
            finishedTests = new ArrayList<>(); //finalized tests that students are able to take
            
            ArrayList<Test> tests = testDAO.getTeacherTests(teacherId);
            
            for (Test test : tests) {
                if (test.getPasscode() == null || test.getPasscode().isEmpty()) {
                    unfinishedTests.add(test);  
                } else {
                    finishedTests.add(test);  
                }
            }
            
            //update view with both lists
            view.updateTestLists(unfinishedTests, finishedTests);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Create a new test
    public void createTest(String testName, Integer teacherId) {
        try {
            testDAO.createTest(testName, teacherId);
            loadTeacherTests(teacherId);  // Update the view with the newly created test
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete a test
    public void deleteTest(Integer testId, Integer teacherId) {
        try {
            boolean success = testDAO.deleteTest(testId);
            if (success) {
                loadTeacherTests(teacherId);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Test getUnfinishedTestAt(int selectedIndex) {
        return unfinishedTests.get(selectedIndex);
    }

    public Test getFinishedTestAt(int selectedIndex) {
        return finishedTests.get(selectedIndex);
    }
    
}


