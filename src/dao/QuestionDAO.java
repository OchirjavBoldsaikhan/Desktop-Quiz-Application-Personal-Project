
package dao;


import java.sql.*;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import qsa.model.Answer;
import qsa.model.DatabaseConnection;
import qsa.model.Question;
import qsa.model.StudentTest;
import qsa.model.StudentTestQuestions;
import qsa.model.Test;

//modifies questions and answers

public class QuestionDAO {

    private Connection conn;
    private PreparedStatement stmt;
    private ResultSet rs;

    private void getConnection() {
        try {
            this.conn = DatabaseConnection.getConnection();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Question> getQuestions(Test test) {
        ArrayList<Question> questionList = new ArrayList<>();
        try {
            getConnection();
            //JOIN query to getConnection question contents from testid
            String query = "SELECT q.id, q.question, a.id, a.answer, a.isCorrect, a.letter " +
                           "FROM questions q " +
                           "JOIN answers a ON q.id = a.questionid " +
                           "WHERE q.testid = ? " 
                           + "ORDER BY q.id ASC, a.letter ASC";

            stmt = conn.prepareStatement(query);
            stmt.setString(1, test.getid().toString());            

            rs = stmt.executeQuery();

            Question currentQuestion = null;

            while (rs.next()) {
                int questionid = rs.getInt("q.id");

                if (currentQuestion == null || (int)currentQuestion.getid() != questionid) {
                    if (currentQuestion != null) {
                        questionList.add(currentQuestion);  //add prev question
                    }
                    //new question obj
                    String question = rs.getString("q.question");
                    currentQuestion = new Question(questionid, question, test.getid());
                }
                //add answer to the current question
                int answerid = rs.getInt("a.id");
                String answer = rs.getString("answer");
                int isCorrect = rs.getInt("isCorrect");
                String letter = rs.getString("letter");
                Answer a = new Answer(answerid, answer, isCorrect, questionid, letter);
                currentQuestion.addAnswer(a);
            }
            //add last question; check if set is not empty
            if (currentQuestion != null) {
                questionList.add(currentQuestion);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return questionList;
    }

    //overloaded
    public ArrayList<Question> getQuestions(Integer testid) {
        ArrayList<Question> questionList = new ArrayList<>();
        try {
            getConnection();
            //JOIN query to getConnection question contents from testid
            String query = "SELECT q.id, q.question, a.id, a.answer, a.isCorrect, a.letter " +
                           "FROM questions q " +
                           "JOIN answers a ON q.id = a.questionid " +
                           "WHERE q.testid = ? " 
                           + "ORDER BY q.id ASC, a.letter ASC";

            stmt = conn.prepareStatement(query);
            stmt.setString(1, testid.toString());            

            rs = stmt.executeQuery();

            Question currentQuestion = null;

            while (rs.next()) {
                int questionid = rs.getInt("q.id");

                if (currentQuestion == null || (int)currentQuestion.getid() != questionid) {
                    if (currentQuestion != null) {
                        questionList.add(currentQuestion);  //add prev question
                    }
                    //new question obj
                    String question = rs.getString("q.question");
                    currentQuestion = new Question(questionid, question, testid);
                }
                //add answer to the current question
                int answerid = rs.getInt("a.id");
                String answer = rs.getString("answer");
                int isCorrect = rs.getInt("isCorrect");
                String letter = rs.getString("letter");
                Answer a = new Answer(answerid, answer, isCorrect, questionid, letter);
                currentQuestion.addAnswer(a);
            }
            //add last question; check if set is not empty
            if (currentQuestion != null) {
                questionList.add(currentQuestion);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return questionList;
    }


    
    //resultset example from below function
// example result set
//columns
// answers.id, answer, answers.questionid, isCorrect, answers.letter, questions.id, questions.question, questions.testid
// 1, cheese, correct, A, 1, what is your favorite food, 1
// 3, goober, incorrect, A, 2, how do you spell golfball, 1
    public ArrayList<StudentTestQuestions> getStudentAnswers(StudentTest studentTest) {
        ArrayList<StudentTestQuestions> responseList = new ArrayList<>();
        try {
            getConnection();
            String query = 
                    "SELECT answers.id, answer, isCorrect, answers.letter, questions.id, questions.question, questions.testid FROM student_questions "
                    + "JOIN answers ON chosenanswerid = answers.id "
                    + "JOIN questions ON answers.questionid = questions.id "
                    + "WHERE studentTestid = ? "
                    + "ORDER BY questions.id ASC";
            stmt = conn.prepareStatement(query);
            stmt.setString(1, studentTest.getid().toString());
            rs = stmt.executeQuery();
        
            while (rs.next()) {
                Integer questionid = rs.getInt("questions.id");
                String question = rs.getString("questions.question");
                Integer testid = rs.getInt("questions.testid");
                Question q = new Question(questionid, question, testid);
                
                Integer answerid = rs.getInt("answers.id");
                String answer = rs.getString("answers.answer");
                Integer isCorrect = rs.getInt("isCorrect");
                String answerLetter = rs.getString("answers.letter");
                Answer chosenAnswer = new Answer(answerid, answer, isCorrect, questionid, answerLetter);
                
                StudentTestQuestions stq = new StudentTestQuestions(q, chosenAnswer);
                responseList.add(stq);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return responseList;
    }
    
    public ArrayList<StudentTestQuestions> getStudentQuestions(StudentTest st) {
        ArrayList<StudentTestQuestions> studentTestQuestions = new ArrayList<>();
        try {
            getConnection();
            String query = 
                    "SELECT answers.id, answer, isCorrect, answers.letter, questions.id, questions.question, questions.testid, chosenanswerid FROM student_questions "
                    + "JOIN questions ON student_questions.questionid = questions.id "
                    + "JOIN answers ON answers.questionid = questions.id "
                    + "WHERE studentTestid = ? "
                    + "ORDER BY questions.id ASC, answers.letter ASC";
            stmt = conn.prepareStatement(query);
            stmt.setString(1, st.getid().toString());
            rs = stmt.executeQuery();
        
            Question currentQuestion = null;
            Answer currentChosenAnswer = null;
            Integer chosenid = null;
            while (rs.next()) {
                Integer questionid = rs.getInt("questions.id");
                if (currentQuestion == null || !Objects.equals(currentQuestion.getid(), questionid)) {
                    if (currentQuestion != null) {
                        StudentTestQuestions sq = new StudentTestQuestions(currentQuestion, currentChosenAnswer);
                        studentTestQuestions.add(sq);
                        //testing
                        if (currentChosenAnswer != null) {
                            System.out.println("CHOSEN ID: " + currentChosenAnswer.getid().toString());
                        } else {
                            System.out.println("EMPTY SELECTION");
                        }
                    }
                    String question = rs.getString("questions.question");
                    Integer testid = rs.getInt("questions.testid");
                    currentQuestion = new Question(questionid, question, testid);
                    chosenid = rs.getInt("chosenanswerid");
                    currentChosenAnswer = null;
                }
                
                Integer answerid = rs.getInt("answers.id");
                String answer = rs.getString("answers.answer");
                Integer isCorrect = rs.getInt("isCorrect");
                String answerLetter = rs.getString("answers.letter");
                Answer answerobj = new Answer(answerid, answer, isCorrect, questionid, answerLetter);
                currentQuestion.addAnswer(answerobj);
                if (Objects.equals(answerobj.getid(), chosenid)) {
                    currentChosenAnswer = answerobj; //alias
                }
            }
            if (currentQuestion != null) {
                StudentTestQuestions sq = new StudentTestQuestions(currentQuestion, currentChosenAnswer);
                studentTestQuestions.add(sq);
                //testing
                if (currentChosenAnswer != null) {
                    System.out.println("CHOSEN ID: " + currentChosenAnswer.getid().toString());
                } else {
                    System.out.println("EMPTY SELECTION");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return studentTestQuestions;
        
    }
     
    public void createRows(StudentTest st) { 
        try {
           
            //create rows for student test
            ArrayList<Question> questions = getQuestions(st.getTest().getid());
            
            String query =
                    "INSERT INTO student_questions(questionid, studentTestid) "
                    + "VALUES(?, ?)";
            
            getConnection();
            conn.setAutoCommit(false);
            stmt = conn.prepareStatement(query);
            
            for (Question q : questions) {
                stmt.setString(1, q.getid().toString());
                stmt.setString(2, st.getid().toString());
                stmt.addBatch();
            }
            
            stmt.executeBatch();
            conn.commit();
        } catch (SQLException ex) {
            Logger.getLogger(QuestionDAO.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            closeResources();
        }
    }

    public void newQuestion(Test test)  {
        try {    
            getConnection();
            conn.setAutoCommit(false);
            //SQL query to add question (with textdummy)
            String query =
            "INSERT INTO questions(question, testid) VALUES(?, ?)";

            stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, "New Question");
            stmt.setString(2, test.getid().toString());
            //execute query
            stmt.executeUpdate();
            rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                Integer questionid = rs.getInt(1);
                query = 
                    "INSERT INTO answers(answer, questionid, isCorrect, letter) "
                    + "VALUES(?, ?, ?, ?)";
                stmt = conn.prepareStatement(query);
                
                stmt.setString(1, "ANSWER1");
                stmt.setString(2, questionid.toString());
                stmt.setString(3, "1");
                stmt.setString(4, "A");
                stmt.executeUpdate();
                
                stmt.setString(1, "ANSWER2");
                stmt.setString(2, questionid.toString());
                stmt.setString(3, "0");
                stmt.setString(4, "B");
                stmt.executeUpdate();
            }
            
            conn.commit();
        } catch (SQLException ex) {
            Logger.getLogger(QuestionDAO.class.getName()).log(Level.SEVERE, null, ex);
            try {
                conn.rollback();
            } catch (SQLException rollBackException) {
                rollBackException.printStackTrace();
            }
        } finally {
            closeResources();
        }
    }

    public void deleteQuestion(int questionId) {
        try {
            getConnection();
            String query = "DELETE FROM questions WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, questionId);
            stmt.executeUpdate();
            //answers are deleted due to CASCADE
        } catch (SQLException ex) {
            Logger.getLogger(QuestionDAO.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            closeResources();
        }
    }

    //no throw
    public void editQuestion(
            ArrayList<Question> questionList, 
            int selectedindex, 
            ArrayList<Answer> newAnsList,
            String updatedQuestion) {  
        try {
            getConnection();
            conn.setAutoCommit(false);

            //get current question id
            Question q = questionList.get(selectedindex); 
            Integer questionid = q.getid();

            //delete all associating answers
            String query = "DELETE FROM answers WHERE questionid = ?";
            stmt = conn.prepareStatement(query);

            stmt.setString(1, questionid.toString());
            stmt.executeUpdate();
            
            query = "INSERT INTO answers (answer, isCorrect, questionid, letter) VALUES (?, ?, ?, ?)";
            stmt = conn.prepareStatement(query);

            for (Answer a : newAnsList) {
                stmt.setString(1, a.getAnswer());
                stmt.setString(2, a.getIsCorrect().toString());
                stmt.setString(3, questionid.toString());
                stmt.setString(4, a.getLetter());
                stmt.addBatch();
            }
            stmt.executeBatch();

            //new updated question
            query =
            "UPDATE questions SET question = ? WHERE id = ?";
            stmt = conn.prepareStatement(query);
            stmt.setString(1, updatedQuestion);
            stmt.setString(2, q.getid().toString());
            stmt.executeUpdate();
            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
            try {
                conn.rollback();
            } catch (SQLException rollBackException) {
                rollBackException.printStackTrace();
            }
        } finally {
            closeResources();
        }
    }
    
    public void saveProgress(StudentTest st, ArrayList<StudentTestQuestions> studentQuestions) {
        try {
            getConnection();
            conn.setAutoCommit(false);
            String query =
                    "UPDATE student_questions SET chosenanswerid = ? WHERE studentTestid = ? AND questionid = ?";
            stmt = conn.prepareStatement(query);
            for (StudentTestQuestions sq : studentQuestions) {
                if (sq.getChosenAnswer() != null) {
                    stmt.setString(1, sq.getChosenAnswer().getid().toString());
                } else {
                    stmt.setString(1, null);
                }
                stmt.setString(2, st.getid().toString());
                stmt.setString(3, sq.getQuestion().getid().toString());
                stmt.addBatch();
            }
            stmt.executeBatch();
            conn.commit();
        } catch (SQLException ex) {
            try {
                conn.rollback();
            } catch (SQLException rollBackException) {
                rollBackException.printStackTrace();
            }
        } finally {
            closeResources();
        }
    }
    
    public void sendTest(StudentTest st) {
        try {
            getConnection();
            String query =
                    "UPDATE student_tests "
                    + "SET isDone = 1, timeEnd = CURRENT_TIMESTAMP "
                    + "WHERE id = ?";
            stmt = conn.prepareStatement(query);
            stmt.setString(1, st.getid().toString());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(QuestionDAO.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            closeResources();
        }
    }
    
    
    
    private void closeResources() {
        try {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

