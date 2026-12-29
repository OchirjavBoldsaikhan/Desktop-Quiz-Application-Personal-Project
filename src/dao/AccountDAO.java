

// try () {} always closes in () block
package dao;

import java.sql.*;
import java.util.ArrayList;
import qsa.model.Account;
import qsa.model.DatabaseConnection;
import qsa.model.StudentTest;
import qsa.model.Test;

public class AccountDAO {
    public boolean add(Account user) {
        String username = user.getUsername();
        char[] password = user.getPassword();
        Integer accType = user.getAccType();
        
        String query =
        "INSERT INTO users (username, password, isTeacher) VALUES (?, ?, ?)";
        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);) {
            
            stmt.setString(1, username);
            stmt.setString(2, new String(password));
            stmt.setString(3, accType.toString());
            
            stmt.executeUpdate();
            
            //add userid to model user obj
            try (ResultSet rs = stmt.getGeneratedKeys();) {
                if (rs.next()) {
                    user.setid(rs.getInt(1));
                    return true;
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        } 
        return false;
    }

    public boolean isDuplicate(String username) {
        String query = "SELECT COUNT(*) FROM users WHERE username = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);) {
            
            stmt.setString(1, username);

            // Execute the query
            try (ResultSet rs = stmt.executeQuery()) {
                // Check if the result set contains any rows where the count is greater than 0
                if (rs.next()) {
                    int count = rs.getInt(1); // Get the count from the result set
                    return count > 0; // If count is greater than 0, it means the username exists
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace(); 
        }
        return true; //will not allow user to login if error occurs
    }
    
    public Account validateLogin(String username, char[] password, Integer accType) {
        String query = "SELECT * FROM users WHERE username = ? AND password = ? AND isTeacher = ?";
        Account user = null;

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(query);) {
            stmt.setString(1, username);
            stmt.setString(2, new String(password)); // Convert char[] to String for query comparison
            stmt.setString(3, accType.toString());

            try (ResultSet rs = stmt.executeQuery();) {
                if (rs.next()) {
                    user = new Account(rs.getInt(1), username, password, rs.getInt("isTeacher"));
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return user;
    }
    
    //returns finished student tests
    //for teacher
    public ArrayList<Account> fetchStudentList(Test test) {
        String query = 
                "SELECT username, studentid, student_tests.timeStart, student_tests.timeEnd, isDone, student_tests.id " + 
                "FROM student_tests " + 
                "JOIN users ON studentid = users.id " + 
                "JOIN tests ON testid = tests.id " + 
                "WHERE tests.id = ? AND isDone = 1 " + 
                "ORDER BY studentid ASC, student_tests.timeEnd ASC"; //assumes that only students are able to take test
        ArrayList<Account> studentList = new ArrayList<>();
        
        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(query);
                ) {
            stmt.setString(1, test.getid().toString());
             try (ResultSet rs = stmt.executeQuery()) {
                Account currentStudent = null;
                while (rs.next()) {
                   int studentid = rs.getInt("studentid");
                   if (currentStudent == null || (int)currentStudent.getid() != studentid) {
                       if (currentStudent != null) {
                          studentList.add(currentStudent);
                       }

                       currentStudent = new Account(studentid, rs.getString("username"), null, 0);
                   } 
                   StudentTest st = new StudentTest(
                           rs.getInt("student_tests.id"),
                           test, 
                           currentStudent, 
                           rs.getInt("student_tests.isDone"), 
                           rs.getTimestamp("student_tests.timeStart"), 
                           rs.getTimestamp("student_tests.timeEnd"));
                   currentStudent.addStudentAttempts(st);
                }
                if (currentStudent != null) {
                    studentList.add(currentStudent);
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        return studentList;
    }
}
