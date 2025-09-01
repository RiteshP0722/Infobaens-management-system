package com.service.impl;

import java.util.List;

import com.dao.StudentDao;
import com.dao.impl.StudentDaoImpl;
import com.model.Student;
import com.service.StudentService;

public class StudentServiceImpl implements StudentService{

//	 private StudentDao studentDao;
//
//	    public StudentServiceImpl() {
//	        this.studentDao = new StudentDaoImpl();
//	    }
//
//	    @Override
//	    public boolean addStudent(Student student) {
//	        return studentDao.addStudent(student);
//	    }
//
//	    @Override   
//	    public boolean updateStudent(Student student) {
//	        return studentDao.updateStudent(student);
//	    }
//
//	    @Override
//	    public boolean deleteStudent(int id) {
//	        return studentDao.deleteStudent(id);
//	    }
//
//	    @Override
//	    public Student getStudentById(int id) {
//	        return studentDao.getStudentById(id);
//	    }
//	    @Override
// 	    public List<Student> getAllStudents() {
//	        return studentDao.getAllStudents();
//	    }
// 
//	    public List<Student> getStudentsByBatchId(String batchId) {
//	        return studentDao.getStudentsByBatchId(batchId);
//	    }
	
	private StudentDao studentDao;

    public StudentServiceImpl() {
        this.studentDao = new StudentDaoImpl();
    }

    @Override
    public boolean addStudent(Student student) {
        return studentDao.addStudent(student);
    }

    @Override
    public boolean updateStudent(Student student) {
        return studentDao.updateStudent(student);
    }

    @Override
    public boolean deleteStudent(int id) {
        return studentDao.deleteStudent(id);
    }

    @Override
    public Student getStudentById(int id) {
        return studentDao.getStudentById(id);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentDao.getAllStudents();
    }

    @Override
    public List<Student> getStudentsByBatchId(int batchId) {   // ✅ int hi use karo
        return studentDao.getStudentsByBatchId(batchId);
        
    }
}
