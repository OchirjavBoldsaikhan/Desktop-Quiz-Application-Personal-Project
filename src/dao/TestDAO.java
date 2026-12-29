
package dao;


import java.sql.*;
import java.util.ArrayList;
import qsa.model.Account;
import qsa.model.DatabaseConnection;
import qsa.model.StudentTest;
import qsa.model.Test;
import qsa.model.TestHolder;

public class TestDAO {

    private Connection conn;
    public void getConnection() {
        try {
            conn = DatabaseConnection.getConnection();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
    public ArrayList<Test> getTeacherTests(Integer teacherId) throws SQLException {
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Test> testList = new ArrayList<>();

        try {
            getConnection();
            String query = "SELECT id, name, passcode FROM tests WHERE teacherid = ?";
            stmt = conn.prepareStatement(query);
            stmt.setInt(1, teacherId);
            rs = stmt.executeQuery();

            while (rs.next()) {
                Test test = new Test(rs.getInt("id"), rs.getString("name"), rs.getString("passcode"), teacherId);
                testList.add(test);
            }
        } finally {
            closeResources(conn, rs, stmt, null);
        }

        return testList;
    }

    public Test createTest(String testName, Integer teacherId) throws SQLException {
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Test test = null;

        try {
            getConnection();
            String query = "INSERT INTO tests (name, teacherid) VALUES (?, ?)";
            stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, testName);
            stmt.setInt(2, teacherId);
            stmt.executeUpdate();

            rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                test = new Test(rs.getInt(1), testName, null, teacherId);
            }
        } finally {
            closeResources(conn, rs, stmt, null);
        }

        return test;
    }

    public boolean deleteTest(Integer testId) throws SQLException {
        PreparedStatement stmt = null;
        boolean success = false;

        try {
            getConnection();
            String query = "DELETE FROM tests WHERE id = ?";
            stmt = conn.prepareStatement(query);
            stmt.setInt(1, testId);
            int rowsAffected = stmt.executeUpdate();
            success = rowsAffected > 0;
        } finally {
            closeResources(conn, null, stmt, null);
        }

        return success;
    }
    
    
    
    public Test getTestById(int testId) throws SQLException {
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            getConnection();
            String query = "SELECT * FROM tests WHERE id = ?";
            stmt = conn.prepareStatement(query);
            stmt.setInt(1, testId);
            rs = stmt.executeQuery();
            if (rs.next()) {
                Test test = new Test(
                        rs.getInt("id"), 
                        rs.getString("name"), 
                        rs.getString("passcode"), 
                        rs.getInt("teacherid"));
                closeResources(conn, rs, stmt, null);
                return test;
            }
            return null;
        } finally {
            closeResources(conn, rs, stmt, null);
        }
    }

    public void updateTestName(Test test) throws SQLException {
        PreparedStatement stmt = null;
        try {
            getConnection();
            String query = "UPDATE tests SET name = ? WHERE id = ?";
            stmt = conn.prepareStatement(query);
            stmt.setString(1, test.getName());
            stmt.setInt(2, test.getid());
            stmt.executeUpdate();
            closeResources(conn, null, stmt, null);        
        } finally {
            closeResources(conn, null, stmt, null);
        }
    }

    public void finalizeTest(Test test) throws SQLException {
        CallableStatement stmt = null;
        try {
            getConnection();
            String query = "{CALL generateUniquePasscodeForTest(?, ?)}";
            stmt = conn.prepareCall(query);
            stmt.setInt(1, test.getid());
            stmt.registerOutParameter(2, Types.VARCHAR);
            stmt.execute();
            test.setPasscode(stmt.getString(2));
        } finally {
            closeResources(conn, null, null, stmt);
        }
    }
    
    //StudentTest
    public void deleteTest(StudentTest test) {
        String query =
        "DELETE FROM student_tests WHERE id = ?";
        conn = null;
        PreparedStatement stmt = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.prepareStatement(query);
            stmt.setString(1, test.getid().toString());
            
            stmt.executeUpdate();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            closeResources(conn, null, stmt, null);
        }
    }
    
    public TestHolder loadTests(Account student) {
        
        conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        TestHolder th = null;
        
        try {
            //arraylists to store tests
            ArrayList<StudentTest> finishedTests = new ArrayList<>();
            ArrayList<StudentTest> unfinishedTests = new ArrayList<>();
            
            //sql query
            conn = DatabaseConnection.getConnection();
            String query =
            "SELECT t.name, t.passcode, t.id, t.teacherid, st.isDone, u.username, st.id, st.timeStart, st.timeEnd "
            + "FROM student_tests AS st " 
            + "JOIN tests AS t ON t.id = st.testid "
            + "JOIN users as u ON u.id = t.teacherid "
            + "WHERE st.studentid = ? "
            + "ORDER BY st.id DESC";
            
            stmt = conn.prepareStatement(query);
            stmt.setString(1, student.getid().toString());            
            
            rs = stmt.executeQuery();
            
            //processing
            while (rs.next()) {
                Test test = new Test(
                        rs.getInt("t.id"), 
                        rs.getString("t.name"), 
                        rs.getString("t.passcode"),
                        rs.getInt("t.teacherid")
                );
                test.setTeacher(rs.getString("u.username"));
                
                StudentTest info = new StudentTest(
                        rs.getInt("st.id"), 
                        test, student, 
                        rs.getInt("isDone"),
                        rs.getTimestamp("st.timeStart"),
                        rs.getTimestamp("st.timeEnd")
                );
                if (rs.getInt("st.isDone") == 1) {
                    finishedTests.add(info);
                } else {
                    unfinishedTests.add(info);
                }
            }
            th = new TestHolder(finishedTests, unfinishedTests);
            return th;
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            //closing resources
            closeResources(conn, rs, stmt, null);
        }
        return th;
    }
    
    //StudentTest
    public Test validateCode(String code, Account student) {
        conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Test test = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);
            
            String query = "SELECT * FROM tests WHERE passcode = ?";
            stmt = conn.prepareStatement(query);
            stmt.setString(1, code);
            rs = stmt.executeQuery();
            
            if (rs.next()) {
                test = new Test(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("passcode"),
                        rs.getInt("teacherid"));
                query = "INSERT INTO student_tests (studentid, testid, isDone, timeStart) VALUES (?, ?, ?, CURRENT_TIMESTAMP)";
                stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
                stmt.setString(1, student.getid().toString());
                stmt.setString(2, test.getid().toString());
                stmt.setString(3, "0"); //isdone is set to false
                stmt.executeUpdate();
                rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    StudentTest st = new StudentTest(rs.getInt(1), test, student, 0, null, null); //timestart is not necessary yet
                    new QuestionDAO().createRows(st);
                }
                conn.commit();
                return test;
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            try {
                if (conn != null) conn.close();
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return test;
    }

    
    
    
    private void closeResources(Connection conn, ResultSet rs, Statement stmt, CallableStatement cstmt) {
       try {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
            if (cstmt != null) cstmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
}
