//package com.controller;
//
//import com.model.Student;
//import com.service.BatchService;
//import com.service.StudentService;
//import com.service.impl.*;
//
//import java.util.List;
//import java.util.Scanner;
//
//
//public class StudentController {
//
//    private final StudentService studentService = new StudentServiceImpl();
//    private final Scanner sc = new Scanner(System.in);
//
//    public void startStudentMenu() {
//        while (true) {
//            System.out.println("\n--- Student Management ---");
//            System.out.println("1. Add Student");
//            System.out.println("2. View All Students");
//            System.out.println("3. View Students by Batch ID");
//            System.out.println("4. Delete Student");
//            System.out.println("5. Back to Main Menu");
//            System.out.print("Enter your choice: ");
//
//            int choice = sc.nextInt();
//            switch (choice) {
//                case 1:
//                    addStudent();
//                    break;
//                case 2:
//                    viewAllStudents();
//                    break;
//                case 3:
//                    viewByBatchId();
//                    break;
//                case 4:
//                    deleteStudent();
//                    break;
//                case 5:
//                	  System.out.println("Returning to Main Menu...");
//                    return;
//                default:
//                    System.out.println("Invalid choice!");
//            }
//        }  
//    }
//
//    private void addStudent() {
//        sc.nextLine(); // consume newline
//        System.out.print("Enter Student Name: ");
//        String name = sc.nextLine();
//        System.out.print("Enter Batch ID: ");
//        String batchId = sc.nextLine();
//
//        Student s = new Student(name, batchId);
//        boolean result = studentService.addStudent(s);
//        if (result) {
//            System.out.println("Student added successfully.");
//        } else {
//            System.out.println("Failed to add student.");
//        }
//    }
//
//    private void viewAllStudents() {
//        List<Student> list = studentService.getAllStudents();
//        list.forEach(System.out::println);
//    }
//
//    private void viewByBatchId() {
//        System.out.print("Enter Batch ID: ");
//        sc.nextLine();
//        int id = sc.nextInt();
//        List<Student> list = BatchService.getStudentsByBatchId(id);
//        list.forEach(System.out::println);
//    }
//
//    private void deleteStudent() {
//        System.out.print("Enter Student ID to delete: ");
//        int id = sc.nextInt();
//        boolean result = studentService.deleteStudent(id);
//        if (result) {
//            System.out.println("Deleted successfully.");
//        } else {
//            System.out.println("Deletion failed.");
//        }
//    }
//	    }



package com.controller;

import com.model.Student;
import com.service.StudentService;
import com.service.impl.StudentServiceImpl;

import java.util.List;
import java.util.Scanner;

public class StudentController {

    private final StudentService studentService = new StudentServiceImpl();
    private final Scanner sc = new Scanner(System.in);

    public void startStudentMenu() {
        while (true) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. View Students by Batch ID");
            System.out.println("4. Delete Student");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // ✅ consume newline

            switch (choice) {
            case 1:
                addStudent();
                break;
            case 2:
                viewAllStudents();
                break;
            case 3:
                viewByBatchId();
                break;
            case 4:
                deleteStudent();
                break;
            case 5:
                System.out.println("Returning to Main Menu...");
                return;
            default:
                System.out.println("Invalid choice!");
        }
            }
        }
    

    private void addStudent() {
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Batch ID: ");
        int batchId = sc.nextInt(); sc.nextLine();

        Student s = new Student(name, batchId);
        boolean result = studentService.addStudent(s);
        System.out.println(result ? "Student added successfully." : "Failed to add student.");
    }

    private void viewAllStudents() {
        List<Student> list = studentService.getAllStudents();
        if (list.isEmpty()) System.out.println("No students found.");
        else list.forEach(System.out::println);
    }

    private void viewByBatchId() {
        System.out.print("Enter Batch ID: ");
        int id = sc.nextInt(); sc.nextLine();
        List<Student> list = studentService.getStudentsByBatchId(id); // ✅ correct call
        if (list.isEmpty()) System.out.println("No students found in this batch.");
        else list.forEach(System.out::println);
    }

    private void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt(); sc.nextLine();
        boolean result = studentService.deleteStudent(id);
        System.out.println(result ? "Deleted successfully." : "Deletion failed.");
    }
}

