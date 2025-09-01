//package com.dao.impl;
//
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.ArrayList;
//import java.util.List;
//
//import com.dao.TestScoreDao;
//import com.model.TestScore;
//import com.util.DBConnection;
//
//public class TestScoreDaoImpl implements TestScoreDao {
//
//	 public boolean addTestScore(TestScore testScore) {
//	        String query = "INSERT INTO test_scores (student_id, test_type, score, test_date) VALUES ( ?, ?, ?, ?)";
//	        try (Connection conn = DBConnection.getConnection();
//	             PreparedStatement ps = conn.prepareStatement(query)) {
//	            ps.setInt(1, testScore.getStudentId());
//	           // ps.setInt(2, testScore.getId());
//	            ps.setString(2, testScore.getTestType());
//	            ps.setDouble(3, testScore.getScore());
//	            ps.setDate(4, new java.sql.Date(testScore.getTestDate().getTime()));
//	            return ps.executeUpdate() > 0;
//	        } catch (SQLException e) {
//	            System.out.println("Error in addTestScore: " + e.getMessage());
//	        }
//	        return false;
//	    }
//
//	     
//	    public boolean updateTestScore(TestScore testScore) {
//	        String query = "UPDATE test_scores SET student_id=?, batch_id=?, test_type=?, score=?, test_date=? WHERE score_id=?";
//	        try (Connection conn = DBConnection.getConnection();
//	             PreparedStatement ps = conn.prepareStatement(query)) {
//	            ps.setInt(1, testScore.getStudentId());
//	            ps.setInt(2, testScore.getId());
//	            ps.setString(3, testScore.getTestType());
//	            ps.setDouble(4, testScore.getScore());
//	            ps.setDate(5, new java.sql.Date(testScore.getTestDate().getTime()));
//	            ps.setInt(6, (int) testScore.getScore());
//	            return ps.executeUpdate() > 0;
//	        } catch (SQLException e) {
//	            System.out.println("Error in updateTestScore: " + e.getMessage());
//	        }
//	        return false;
//	    }
//
//	     
//	    public boolean deleteTestScore(int scoreId) {
//	        String query = "DELETE FROM test_scores WHERE score_id=?";
//	        try (Connection conn = DBConnection.getConnection();
//	             PreparedStatement ps = conn.prepareStatement(query)) {
//	            ps.setInt(1, scoreId);
//	            return ps.executeUpdate() > 0;
//	        } catch (SQLException e) {
//	            System.out.println("Error in deleteTestScore: " + e.getMessage());
//	        }
//	        return false;
//	    }
//
//	   
//	    public TestScore getTestScoreById(int scoreId) {
//	        String query = "SELECT * FROM test_scores WHERE score_id=?";
//	        try (Connection conn = DBConnection.getConnection();
//	             PreparedStatement ps = conn.prepareStatement(query)) {
//	            ps.setInt(1, scoreId);
//	            ResultSet rs = ps.executeQuery();
//	            if (rs.next()) {
//	                return mapResultSetToTestScore(rs);
//	            }
//	        } catch (SQLException e) {
//	            System.out.println("Error in getTestScoreById: " + e.getMessage());
//	        }
//	        return null;
//	    }
//
//	   
//	    public List<TestScore> getAllTestScores() {
//	        List<TestScore> list = new ArrayList<>();
//	        String query = "SELECT * FROM test_scores";
//	        try (Connection conn = DBConnection.getConnection();
//	             PreparedStatement ps = conn.prepareStatement(query);
//	             ResultSet rs = ps.executeQuery()) {
//	            while (rs.next()) {
//	                list.add(mapResultSetToTestScore(rs));
//	            }
//	        } catch (SQLException e) {
//	            System.out.println("Error in getAllTestScores: " + e.getMessage());
//	        }
//	        return list;
//	    }
//
//	      public List<TestScore> getTestScoresByStudentId(int studentId) {
//	        List<TestScore> list = new ArrayList<>();
//	        String query = "SELECT * FROM test_scores WHERE student_id=?";
//	        try (Connection conn = DBConnection.getConnection();
//	             PreparedStatement ps = conn.prepareStatement(query)) {
//	            ps.setInt(1, studentId);
//	            ResultSet rs = ps.executeQuery();
//	            while (rs.next()) {
//	                list.add(mapResultSetToTestScore(rs));
//	            }
//	        } catch (SQLException e) {
//	            System.out.println("Error in getTestScoresByStudentId: " + e.getMessage());
//	        }
//	        return list;
//	    }
//
//	     
//	    public List<TestScore> getTestScoresByBatchId(int batchId) {
//	        List<TestScore> list = new ArrayList<>();
//	        String query = "SELECT * FROM test_scores WHERE batch_id=?";
//	        try (Connection conn = DBConnection.getConnection();
//	             PreparedStatement ps = conn.prepareStatement(query)) {
//	            ps.setInt(1, batchId);
//	            ResultSet rs = ps.executeQuery();
//	            while (rs.next()) {
//	                list.add(mapResultSetToTestScore(rs));
//	            }
//	        } catch (SQLException e) {
//	            System.out.println("Error in getTestScoresByBatchId: " + e.getMessage());
//	        }
//	        return list;
//	    }
//
//	    private TestScore mapResultSetToTestScore(ResultSet rs) throws SQLException {
//	        TestScore ts = new TestScore();
//	        ts.setScore(rs.getInt("score_id"));
//	        ts.setStudentId(rs.getInt("student_id"));
//	        ts.setId(rs.getInt("batch_id"));
//	        ts.setTestType(rs.getString("test_type"));
//	        ts.setScore(rs.getDouble("score"));
//	        ts.setTestDate(rs.getDate("test_date"));
//	        return ts;
//	    }
//}


package com.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.dao.TestScoreDao;
import com.model.TestScore;
import com.util.DBConnection;

public class TestScoreDaoImpl implements TestScoreDao {

    public boolean addTestScore(TestScore testScore) {
        String query = "INSERT INTO test_scores (student_id, batch_id, test_type, score, test_date) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, testScore.getStudentId());
            ps.setInt(2, testScore.getBatchId()); // ✅ include batch
            ps.setString(3, testScore.getTestType());
            ps.setDouble(4, testScore.getScore());
            ps.setDate(5, new java.sql.Date(testScore.getTestDate().getTime()));
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error in addTestScore: " + e.getMessage());
        }
        return false;
    }

    public boolean updateTestScore(TestScore testScore) {
        String query = "UPDATE test_scores SET student_id=?, batch_id=?, test_type=?, score=?, test_date=? WHERE score_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, testScore.getStudentId());
            ps.setInt(2, testScore.getBatchId());
            ps.setString(3, testScore.getTestType());
            ps.setDouble(4, testScore.getScore());
            ps.setDate(5, new java.sql.Date(testScore.getTestDate().getTime()));
            ps.setInt(6, testScore.getScoreId()); // ✅ correct PK
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error in updateTestScore: " + e.getMessage());
        }
        return false;
    }

    public boolean deleteTestScore(int scoreId) {
        String query = "DELETE FROM test_scores WHERE score_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, scoreId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error in deleteTestScore: " + e.getMessage());
        }
        return false;
    }

    public TestScore getTestScoreById(int scoreId) {
        String query = "SELECT * FROM test_scores WHERE score_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, scoreId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return map(rs);
            }
        } catch (SQLException e) {
            System.out.println("Error in getTestScoreById: " + e.getMessage());
        }
        return null;
    }

    public List<TestScore> getAllTestScores() {
        List<TestScore> list = new ArrayList<>();
        String query = "SELECT * FROM test_scores";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error in getAllTestScores: " + e.getMessage());
        }
        return list;
    }

    public List<TestScore> getTestScoresByStudentId(int studentId) {
        List<TestScore> list = new ArrayList<>();
        String query = "SELECT * FROM test_scores WHERE student_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(map(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error in getTestScoresByStudentId: " + e.getMessage());
        }
        return list;
    }

    public List<TestScore> getTestScoresByBatchId(int batchId) {
        List<TestScore> list = new ArrayList<>();
        String query = "SELECT * FROM test_scores WHERE batch_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, batchId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(map(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error in getTestScoresByBatchId: " + e.getMessage());
        }
        return list;
    }

    private TestScore map(ResultSet rs) throws SQLException {
        TestScore ts = new TestScore();
        ts.setScoreId(rs.getInt("score_id"));     // ✅ correct field
        ts.setStudentId(rs.getInt("student_id"));
        ts.setBatchId(rs.getInt("batch_id"));     // ✅ correct field
        ts.setTestType(rs.getString("test_type"));
        ts.setScore(rs.getDouble("score"));
        ts.setTestDate(rs.getDate("test_date"));
        return ts;
    }
}

