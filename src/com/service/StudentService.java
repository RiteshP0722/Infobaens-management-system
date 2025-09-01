
package com.service;

import java.util.List;

import com.model.Student;

public interface StudentService {

	 boolean addStudent(Student student);
	    boolean updateStudent(Student student);
	    boolean deleteStudent(int id);
	    Student getStudentById(int id);
	    List<Student> getAllStudents();
	    List<Student> getStudentsByBatchId(int batchId);
	 //   List<Student> getStudentsByBatchId(int id);

}
