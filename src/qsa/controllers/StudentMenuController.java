
package qsa.controllers;

import dao.TestDAO;
import qsa.gui.StudentMenu;
import qsa.model.Account;
import qsa.model.StudentTest;
import qsa.model.Test;
import qsa.model.TestHolder;

public class StudentMenuController {
    
    private StudentMenu view;
    private TestDAO dao;
    private Account student;
    
    public StudentMenuController(StudentMenu view, Account student) {
        this.dao = new TestDAO();
        this.view = view;
        this.student = student;
    }
    
    public void deleteTest(StudentTest test) {
        dao.deleteTest(test);
    }
    
    public void loadTests() {
        TestHolder th = dao.loadTests(student);
        view.loadTests(th);
    }
    
    public Test validateCode(String code) {
        Test test = dao.validateCode(code, student);
        return test;
    }
}
