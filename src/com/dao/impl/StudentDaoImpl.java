//package com.dao.impl;
//
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.ArrayList;
//import java.util.List;
//
//import com.dao.StudentDao;
//import com.model.Student;
//import com.util.DBConnection;
//
//public class StudentDaoImpl implements StudentDao {
//
//	
//	 private Connection conn;
//
//	    public StudentDaoImpl() {
//	        conn = DBConnection.getConnection();
//	    }
//
//	     
//	    public boolean addStudent(Student student) {
//	        String query = "INSERT INTO students(name, batch_id, technical_score, communication_score) VALUES (?, ?, ?, ?)";
//	        try (PreparedStatement ps = conn.prepareStatement(query)) {
//	            ps.setString(1, student.getName());
//	            ps.setString(2, student.getBatchId());
//	            ps.setDouble(3, student.getTechnicalScore());
//	            ps.setDouble(4, student.getCommunicationScore());
//	            return ps.executeUpdate() > 0;
//	        } catch (SQLException e) {
//	            System.out.println("Error in addStudent: " + e.getMessage());
//	        }
//	        return false;
//	    }
//
//	   
//	    public boolean updateStudent(Student student) {
//	        String query = "UPDATE students SET name = ?, batch_id = ?, technical_score = ?, communication_score = ? WHERE id = ?";
//	        try (PreparedStatement ps = conn.prepareStatement(query)) {
//	            ps.setString(1, student.getName());
//	            ps.setString(2, student.getBatchId());
//	            ps.setDouble(3, student.getTechnicalScore());
//	            ps.setDouble(4, student.getCommunicationScore());
//	            ps.setInt(5, student.getId());
//	            return ps.executeUpdate() > 0;
//	        } catch (SQLException e) {
//	            System.out.println("Error in updateStudent: " + e.getMessage());
//	        }
//	        return false;
//	    }
//
//	    @Override
//	    public boolean deleteStudent(int id) {
//	        String query = "DELETE FROM students WHERE id = ?";
//	        try (PreparedStatement ps = conn.prepareStatement(query)) {
//	            ps.setInt(1, id);
//	            return ps.executeUpdate() > 0;
//	        } catch (SQLException e) {
//	            System.out.println("Error in deleteStudent: " + e.getMessage());
//	        }
//	        return false;
//	    }
//
//	    @Override
//	    public Student getStudentById(int id) {
//	        String query = "SELECT * FROM students WHERE id = ?";
//	        try (PreparedStatement ps = conn.prepareStatement(query)) {
//	            ps.setInt(1, id);
//	            ResultSet rs = ps.executeQuery();
//	            if (rs.next()) {
//	                return new Student(
//	                    rs.getInt("id"),
//	                    rs.getString("name"),
//	                    rs.getString("batch_id"),
//	                    rs.getDouble("technical_score"),
//	                    rs.getDouble("communication_score")
//	                );
//	            }
//	        } catch (SQLException e) {
//	            System.out.println("Error in getStudentById: " + e.getMessage());
//	        }
//	        return null;
//	    }
// 
//	    public List<Student> getAllStudents() {
//	        String query = "SELECT * FROM students";
//	        List<Student> list = new ArrayList<>();
//	        try (PreparedStatement ps = conn.prepareStatement(query);
//	             ResultSet rs = ps.executeQuery()) {
//	            while (rs.next()) {
//	                Student student = new Student(
//	                    rs.getInt("id"),
//	                    rs.getString("name"),
//	                    rs.getString("batch_id"),
//	                    rs.getDouble("technical_score"),
//	                    rs.getDouble("communication_score")
//	                );
//	                list.add(student);
//	            }
//	        } catch (SQLException e) {
//	            System.out.println("Error in getAllStudents: " + e.getMessage());
//	        }
//	        return list;
//	    }
//
//	    @Override
//	    public List<Student> getStudentsByBatchId(int batchId) {
//	        String query = "SELECT * FROM students WHERE batch_id = ?";
//	        List<Student> list = new ArrayList<>();
//	        try (PreparedStatement ps = conn.prepareStatement(query)) {
//	            ps.setInt(1, batchId);
//	            ResultSet rs = ps.executeQuery();
//	            while (rs.next()) {
//	                Student student = new Student(
//	                    rs.getInt("id"),
//	                    rs.getString("name"),
//	                    rs.getString("batch_id"),
//	                    rs.getDouble("technical_score"),
//	                    rs.getDouble("communication_score")
//	                );
//	                list.add(student);
//	            }
//	        } catch (SQLException e) {
//	            System.out.println("Error in getStudentsByBatchId: " + e.getMessage());
//	        }
//	        return list;
//	    }
//}


package com.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.dao.StudentDao;
import com.model.Student;
import com.util.DBConnection;

public class StudentDaoImpl implements StudentDao {

    private Connection conn;

    public StudentDaoImpl() {
        conn = DBConnection.getConnection();
    }

    public boolean addStudent(Student student) {
        String query = "INSERT INTO students(name, batch_id, technical_score, communication_score) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, student.getName());
            ps.setInt(2, student.getBatchId()); // ✅ int
            ps.setDouble(3, student.getTechnicalScore());
            ps.setDouble(4, student.getCommunicationScore());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error in addStudent: " + e.getMessage());
        }
        return false;
    }

    public boolean updateStudent(Student student) {
        String query = "UPDATE students SET name = ?, batch_id = ?, technical_score = ?, communication_score = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, student.getName());
            ps.setInt(2, student.getBatchId()); // ✅ int
            ps.setDouble(3, student.getTechnicalScore());
            ps.setDouble(4, student.getCommunicationScore());
            ps.setInt(5, student.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error in updateStudent: " + e.getMessage());
        }
        return false;
    }

    public boolean deleteStudent(int id) {
        String query = "DELETE FROM students WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error in deleteStudent: " + e.getMessage());
        }
        return false;
    }

    public Student getStudentById(int id) {
        String query = "SELECT * FROM students WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("batch_id"),          // ✅ int
                    rs.getDouble("technical_score"),
                    rs.getDouble("communication_score")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error in getStudentById: " + e.getMessage());
        }
        return null;
    }

    public List<Student> getAllStudents() {
        String query = "SELECT * FROM students";
        List<Student> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Student student = new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("batch_id"),          // ✅ int
                    rs.getDouble("technical_score"),
                    rs.getDouble("communication_score")
                );
                list.add(student);
            }
        } catch (SQLException e) {
            System.out.println("Error in getAllStudents: " + e.getMessage());
        }
        return list;
    }

    public List<Student> getStudentsByBatchId(int batchId) {
        String query = "SELECT * FROM students WHERE batch_id = ?";
        List<Student> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, batchId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Student student = new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("batch_id"),          // ✅ int
                    rs.getDouble("technical_score"),
                    rs.getDouble("communication_score")
                );
                list.add(student);
            }
        } catch (SQLException e) {
            System.out.println("Error in getStudentsByBatchId: " + e.getMessage());
        }
        return list;
    }
}

