
package qsa.controllers;

import dao.AccountDAO;
import java.util.ArrayList;
import qsa.gui.ViewStudents;
import qsa.model.Account;
import qsa.model.Test;


public class ViewStudentsController {
    private ViewStudents view;
    private AccountDAO dao;
    private Test test;
    
    public ViewStudentsController(ViewStudents view, Test test) {
        this.view = view;
        this.dao = new AccountDAO();
        this.test = test;
    }
    
    public void loadStudentTests() {
        ArrayList<Account> studentList = dao.fetchStudentList(test);
        view.loadStudentList(studentList);
    }
}
