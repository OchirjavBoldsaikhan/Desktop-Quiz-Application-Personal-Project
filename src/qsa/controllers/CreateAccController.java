package qsa.controllers;

import javax.swing.JOptionPane;
import qsa.gui.CreateAcc;
import qsa.gui.StudentMenu;
import qsa.gui.TeacherMenu;
import qsa.model.Account;
import dao.AccountDAO;

public class CreateAccController {

    private AccountDAO accountDAO;
    private CreateAcc view;

    public CreateAccController(CreateAcc view) {
        this.accountDAO = new AccountDAO();
        this.view = view;
    }
    
    public static final int TEACHER = 1;
    public static final int STUDENT = 0;

    // Method to validate account fields
    private boolean isValidAccount(String username, char[] password) {
        if (username.isEmpty() || password.length == 0) {
            JOptionPane.showMessageDialog(
                    view, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (accountDAO.isDuplicate(username)) {
            JOptionPane.showMessageDialog(view, 
                    "Please choose another username", "Duplicate Username", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    public void createAccount(String username, char[] password, Integer accType) {

        if (!isValidAccount(username, password)) {
            return; // Return early if validation fails
        }
        
        Account user = new Account(null, username, password, accType);

      
        if (accountDAO.add(user)) {
            view.dispose(); 
            
            if (user.getAccType() == TEACHER) {
                TeacherMenu.display(user); 
            } else {
                StudentMenu.display(user); 
            }
        } else {
            JOptionPane.showMessageDialog(view, "Account creation failed. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

