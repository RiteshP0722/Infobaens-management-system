//package com.controller;
//
//import java.sql.Date;
//import java.text.SimpleDateFormat;
//import java.util.List;
//import java.util.Scanner;
// import com.model.TestScore;
//import com.service.TestScoreService;
//import com.service.impl.TestScoreServiceImpl;
//
//public class TestScoreController {
//
//
//    private final TestScoreService testScoreService = new TestScoreServiceImpl();
//    private final Scanner sc = new Scanner(System.in);
//
//    public void startTestScoreMenu() {
//        while (true) {
//            System.out.println("\n--- Test Score Management ---");
//            System.out.println("1. Add Test Score");
//            System.out.println("2. View All Test Scores");
//            System.out.println("3. View Test Scores by Student ID");
//            System.out.println("4. Delete Test Score");
//            System.out.println("5. Back to Main Menu");
//            System.out.print("Enter your choice: ");
//
//            int choice = sc.nextInt();
//            switch (choice) {
//                case 1:
//                    addTestScore();
//                    break;
//                case 2:
//                    viewAllTestScores();
//                    break;
//                case 3:
//                    viewByStudentId();
//                    break;
//                case 4:
//                    deleteTestScore();
//                    break;
//                case 5:
//                    return;
//                default:
//                    System.out.println("Invalid choice!");
//            }
//        }
//    }
//
//    private void addTestScore() {
//        try {
//            sc.nextLine(); // consume newline
//
//            System.out.print("Enter Student ID: ");
//            int studentId = Integer.parseInt(sc.nextLine());
//
//            System.out.print("Enter Test Type (Technical / Communication): ");
//            String testType = sc.nextLine().trim();
//
//            System.out.print("Enter Score (0-10): ");
//            double score = Double.parseDouble(sc.nextLine());
//
//            System.out.print("Enter Test Date (yyyy-MM-dd): ");
//            String dateStr = sc.nextLine();
//            Date testDate = Date.valueOf(dateStr); // direct conversion
//
//            TestScore ts = new TestScore(studentId, testType, score, testDate);
//            boolean success = testScoreService.addTestScore(ts);
//
//            if (success) {
//                System.out.println("✅ Test score added successfully.");
//            } else {
//                System.out.println("❌ Failed to add test score.");
//            }
//        } catch (Exception e) {
//            System.out.println("Error in input: " + e.getMessage());
//        }
//    }
//
//    private void viewAllTestScores() {
//        List<TestScore> list = testScoreService.getAllTestScores();
//        list.forEach(System.out::println);
//    }
//
//    private void viewByStudentId() {
//        System.out.print("Enter Student ID: ");
//        int studentId = sc.nextInt();
//        List<TestScore> list = testScoreService.getTestScoresByStudentId(studentId);
//        list.forEach(System.out::println);
//    }
//
//    private void deleteTestScore() {
//        System.out.print("Enter Test Score ID to delete: ");
//        int scoreId = sc.nextInt();
//        boolean result = testScoreService.deleteTestScore(scoreId);
//        if (result) {
//            System.out.println("Deleted successfully.");
//        } else {
//            System.out.println("Deletion failed.");
//        }
//    }}

package com.controller;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;
import com.model.TestScore;
import com.service.TestScoreService;
import com.service.impl.TestScoreServiceImpl;

public class TestScoreController {

    private final TestScoreService testScoreService = new TestScoreServiceImpl();
    private final Scanner sc = new Scanner(System.in);

    public void startTestScoreMenu() {
        while (true) {
            System.out.println("\n--- Test Score Management ---");
            System.out.println("1. Add Test Score");
            System.out.println("2. View All Test Scores");
            System.out.println("3. View Test Scores by Student ID");
            System.out.println("4. Delete Test Score");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // ✅ consume newline

            switch (choice) {
            case 1:
                addTestScore();
                break;
            case 2:
                viewAllTestScores();
                break;
            case 3:
                viewByStudentId();
                break;
            case 4:
                deleteTestScore();
                break;
            case 5:
                System.out.println("Returning to Main Menu...");
                return;
            default:
                System.out.println("Invalid choice!");
        }

            }
        }
    

    private void addTestScore() {
        try {
            System.out.print("Enter Student ID: ");
            int studentId = sc.nextInt(); sc.nextLine();

            System.out.print("Enter Batch ID: ");
            int batchId = sc.nextInt(); sc.nextLine(); // ✅ needed for DAO

            String testType;
            while (true) {
                System.out.print("Enter Test Type (Technical / Communication): ");
                testType = sc.nextLine().trim();
                if (testType.equalsIgnoreCase("Technical") || testType.equalsIgnoreCase("Communication")) break;
                System.out.println("❌ Invalid test type! Please enter 'Technical' or 'Communication'.");
            }

            double score;
            while (true) {
                System.out.print("Enter Score (0-10): ");
                score = sc.nextDouble(); sc.nextLine();
                if (score >= 0 && score <= 10) break;
                System.out.println("❌ Invalid score! Must be between 0 and 10.");
            }

            System.out.print("Enter Test Date (yyyy-MM-dd): ");
            String dateStr = sc.nextLine();
            Date testDate = Date.valueOf(dateStr);

            TestScore ts = new TestScore(studentId, batchId, testType, score, testDate);
            boolean success = testScoreService.addTestScore(ts);
            System.out.println(success ? "✅ Test score added successfully." : "❌ Failed to add test score.");
        } catch (Exception e) {
            System.out.println("⚠️ Error in input: " + e.getMessage());
        }
    }

    private void viewAllTestScores() {
        List<TestScore> list = testScoreService.getAllTestScores();
        if (list.isEmpty()) System.out.println("No test scores found.");
        else list.forEach(System.out::println);
    }

    private void viewByStudentId() {
        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt(); sc.nextLine();
        List<TestScore> list = testScoreService.getTestScoresByStudentId(studentId);
        if (list.isEmpty()) System.out.println("No test scores found for this student.");
        else list.forEach(System.out::println);
    }

    private void deleteTestScore() {
        System.out.print("Enter Test Score ID to delete: ");
        int scoreId = sc.nextInt(); sc.nextLine();
        boolean result = testScoreService.deleteTestScore(scoreId);
        System.out.println(result ? "Deleted successfully." : "Deletion failed.");
    }
}

