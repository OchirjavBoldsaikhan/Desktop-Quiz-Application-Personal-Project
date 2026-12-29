
package qsa.model;
import java.time.LocalDateTime;
import java.sql.Timestamp;
import java.util.ArrayList;

public class StudentTest {
    private Integer id;
    private Test test;
    private Account student;
    private Integer isDone;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private ArrayList<StudentTestQuestions> testQuestions;
    
    public StudentTest(Integer id, Test test, Account student, Integer isDone, Timestamp startTime, Timestamp endTime) {
        this.id = id;
        this.test = test;
        this.student = student;
        this.isDone = isDone;
        if (startTime != null) {
            this.startTime = startTime.toLocalDateTime();
        }
        if (endTime != null) {
            this.endTime = endTime.toLocalDateTime();
        }
    }
    
    public void setQuestions(ArrayList<StudentTestQuestions> testQuestions) {
        this.testQuestions = testQuestions;
    }
    
    public ArrayList<StudentTestQuestions> getTestQuestions() {
        return testQuestions;
    }
    
    public Integer getid() {
        return id;
    }
    public Test getTest() {
        return test;
    }
    public Account getStudent() {
        return student;
    }
    public Integer isDone() {
        return isDone;
    }
    public LocalDateTime getStartTime() {
        return startTime;
    }
    public LocalDateTime getEndTime() {
        return endTime;
    }
}
