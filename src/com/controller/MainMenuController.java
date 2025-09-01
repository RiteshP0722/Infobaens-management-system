//package com.controller;
//
//import java.util.Scanner;
//
//public class MainMenuController {
//
//	  private BatchController batchController = new BatchController();
//	    private StudentController studentController = new StudentController();
//	 //   private ReportController reportController = new ReportController();
//
//   // private final BatchController batchController = new BatchController();
//    private final Scanner sc = new Scanner(System.in);
//
// //   private final StudentController studentController = new StudentController();
//    private final TestScoreController testScoreController = new TestScoreController(); // ✅ नया जोड़ा
//
//    
//    public void startMainMenu() {
//        while (true) {
//            System.out.println("\n========= InfoBeans Monthly Test System =========");
//            System.out.println("1. View Batches");
//            System.out.println("2. Create New Batch");
//            System.out.println("3. View All Batch Combined Averages");
//            System.out.println("4. Manage Students");
//            System.out.println("5. Manage Test Scores");
//            System.out.println("6. Exit");
//            System.out.print("Enter your choice: ");
//
//            int choice = sc.nextInt();
//
//            switch (choice) {
//            case 1:
//                batchController.showBatchList();
//             
//                break;
//            case 2:
//                batchController.createBatch();
//                break;
//            case 3:
//            	  batchController.viewAllBatchCombinedAverages(); // ✅ combined average call
//                  break;
//            case 4:
//                StudentController studentController = new StudentController(); // ✅ Create instance
//                studentController.startStudentMenu(); // ✅ Call new student menu
//                break;
//                
//            case 5:
//                testScoreController.startTestScoreMenu(); // ✅ अब TestScore menu खुलेगा
//                break;
//                
//            case 6:
//                System.out.println("Exiting the system. Goodbye!");
//                System.exit(0);
//            default:
//                System.out.println("Invalid choice! Try again.");
//        }
//        }
//    }
//}



package com.controller;

import java.util.Scanner;

public class MainMenuController {

    private final BatchController batchController = new BatchController();
    private final StudentController studentController = new StudentController();
    private final TestScoreController testScoreController = new TestScoreController();
    private final Scanner sc = new Scanner(System.in);

    public void startMainMenu() {
        while (true) {
            System.out.println("\n========= InfoBeans Monthly Test System =========");
            System.out.println("1. View Batches");
            System.out.println("2. Create New Batch");
            System.out.println("3. View All Batch Combined Averages");
            System.out.println("4. Manage Students");
            System.out.println("5. Manage Test Scores");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // ✅ consume newline

            switch (choice) {
            case 1:
                batchController.showBatchList();
                break;
            case 2:
                batchController.createBatch();
                break;
            case 3:
                batchController.viewAllBatchCombinedAverages();
                break;
            case 4:
                studentController.startStudentMenu();
                break;
            case 5:
                testScoreController.startTestScoreMenu();
                break;
            case 6:
                System.out.println("Exiting the system. Goodbye!");
                return;
            default:
                System.out.println("Invalid choice! Try again.");
        }

            }
        }
    }


