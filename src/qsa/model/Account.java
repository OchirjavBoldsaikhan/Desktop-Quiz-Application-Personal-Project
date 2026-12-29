
package qsa.model;

import java.util.ArrayList;

public class Account {
    private Integer id;
    private String username;
    private char[] password;
    private Integer accType;
    private ArrayList<StudentTest> studentAttempts = new ArrayList<>();
    
    public Account(Integer id, String username, char[] password, Integer accType) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.accType = accType;
    }
    //modifiers
    public void setUsername(String u) {
        username = u;
    }
    
    public void setPassword(char[] p) {
        password = p;
    }
    
    public void setid(Integer id) {
        this.id = id;
    }
    
    //getters
    public Integer getid() {
        return id;
    }
    
    public String getUsername() {
        return username;
    }
    
    public char[] getPassword() {
        return password;
    }
    
    public Integer getAccType() {
        return accType;
    }
    
    //student account
    public void addStudentAttempts(StudentTest st) {
        this.studentAttempts.add(st);
    }
    
    public ArrayList<StudentTest> getStudentAttempts() {
        return this.studentAttempts;
    }
}
