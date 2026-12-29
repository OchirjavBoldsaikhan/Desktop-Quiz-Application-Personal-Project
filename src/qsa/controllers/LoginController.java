
package qsa.controllers;

import javax.swing.JOptionPane;
import qsa.gui.Login;
import qsa.gui.StudentMenu;
import qsa.gui.TeacherMenu;
import qsa.model.Account;
import dao.AccountDAO;

public class LoginController {
    private Login view; 
    private AccountDAO accountDAO;
    public static final int TEACHER = 1;
    public static final int STUDENT = 0;

    public LoginController(Login view) {
        this.view = view;
        this.accountDAO = new AccountDAO();
    }

    // Handles the login process
    public void handleLogin(String username, char[] password, Integer accType) {
        Account user = accountDAO.validateLogin(username, password, accType);

        if (user != null) {
            view.dispose();  
            if (user.getAccType() == TEACHER) {
                TeacherMenu.display(user);
            } else {
                StudentMenu.display(user);
            }
        } else {
            JOptionPane.showMessageDialog(view, "Incorrect login credentials");
        }
    }
}

