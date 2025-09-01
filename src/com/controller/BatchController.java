//package com.controller;
//
//import java.util.List;
//import java.util.Scanner;
//
//import com.model.Batch;
//import com.service.BatchService;
//import com.service.impl.BatchServiceImpl;
//
//public class BatchController {
//
//	 private Scanner sc = new Scanner(System.in);
//	    private BatchService batchService = new BatchServiceImpl();
//
//	    public void batchMenu() {
//	        int choice;
//	        do {
//	            System.out.println("\n---- Batch Menu ----");
//	            System.out.println("1. Add Batch");
//	            System.out.println("2. View All Batches");
//	            System.out.println("3. Update Batch");
//	            System.out.println("4. Delete Batch");
//	            System.out.println("5. Back to Main Menu");
//	            System.out.print("Enter your choice: ");
//	            choice = sc.nextInt();
//	            sc.nextLine(); // consume newline
//
//	            switch (choice) {
//	                case 1:
//	                    addBatch();
//	                    break;
//	                case 2:
//	                    viewAllBatches();
//	                    break;
//	                case 3:
//	                    updateBatch();
//	                    break;
//	                case 4:
//	                    deleteBatch();
//	                    break;
//	                case 5:
//	                    System.out.println("Returning to main menu...");
//	                    break;
//	                default:
//	                    System.out.println("Invalid choice!");
//	            }
//	        } while (choice != 5);
//	    }
//
//	    private void addBatch() {
//	        System.out.print("Enter Batch Name: ");
//	        String name = sc.nextLine();
//	        Batch batch = new Batch(name);
//	        boolean success = batchService.addBatch(batch);
//	        System.out.println(success ? "Batch added!" : "Failed to add batch.");
//	    }
//
//	    private void viewAllBatches() {
//	        List<Batch> batches = batchService.getAllBatches();
//	        if (batches.isEmpty()) {
//	            System.out.println("No batches found.");
//	        } else {
//	            batches.forEach(System.out::println);
//	        }
//	    }
//
//	    private void updateBatch() {
//	        System.out.print("Enter Batch ID to update: ");
//	        int id = sc.nextInt();
//	        sc.nextLine();
//	        Batch existing = batchService.getBatchById(id);
//	        if (existing == null) {
//	            System.out.println("Batch not found.");
//	            return;
//	        }
//	        System.out.print("Enter new Batch Name: ");
//	        String name = sc.nextLine();
//	        existing.setName(name);
//	        boolean updated = batchService.updateBatch(existing);
//	        System.out.println(updated ? "Batch updated!" : "Failed to update.");
//	    }
//
//	    private void deleteBatch() {
//	        System.out.print("Enter Batch ID to delete: ");
//	        int id = sc.nextInt();
//	        sc.nextLine();
//	        boolean deleted = batchService.deleteBatch(id);
//	        System.out.println(deleted ? "Batch deleted!" : "Failed to delete.");
//	    }
//	    public void showBatchList() {
//	        viewAllBatches();
//	    }
//
//	    public void createBatch() {
//	        addBatch();
//	    }
//	    public void viewAllBatchCombinedAverages() {
//	        List<Batch> batches = batchService.getAllBatches();
//	        if (batches.isEmpty()) {
//	            System.out.println("No batches found.");
//	            return;
//	        }
//	    
//	    
//}
//}


package com.controller;

import java.util.List;
import java.util.Scanner;

import com.model.Batch;
import com.model.Student;
import com.service.BatchService;
import com.service.StudentService;
import com.service.impl.BatchServiceImpl;
import com.service.impl.StudentServiceImpl;

public class BatchController {

    private final Scanner sc = new Scanner(System.in);
    private final BatchService batchService = new BatchServiceImpl();
    private final StudentService studentService = new StudentServiceImpl(); // ✅ for averages

    public void batchMenu() {
        int choice;
        do {
            System.out.println("\n---- Batch Menu ----");
//            System.out.println("1. Add Batch");
//            System.out.println("2. View All Batches");
//            System.out.println("3. Update Batch");
//            System.out.println("4. Delete Batch");
//            System.out.println("5. Back to Main Menu");
//            System.out.print("Enter your choice: ");
           // System.out.println("\n---- Batch Dashboard (" + batch.getName() + ") ----");
            System.out.println("1. View Students");
            System.out.println("2. Add Student");
            System.out.println("3. View Test Scores");
            System.out.println("4. Add Test Score");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // ✅ consume newline

            switch (choice) {
            case 1:
                addBatch();
                break;
            case 2:
                viewAllBatches();
                break;
            case 3:
                updateBatch();
                break;
            case 4:
                deleteBatch();
                break;
            case 5:
                System.out.println("Returning to main menu...");
                break;
            default:
                System.out.println("Invalid choice!");
        }

        } while (choice != 5);
    }

    public void showBatchList() { viewAllBatches(); }
    public void createBatch() { addBatch(); }

    private void addBatch() {
        System.out.print("Enter Batch Name: ");
        String name = sc.nextLine();
        Batch batch = new Batch(name);
        boolean success = batchService.addBatch(batch);
        System.out.println(success ? "Batch added!" : "Failed to add batch.");
    }

    private void viewAllBatches() {
        List<Batch> batches = batchService.getAllBatches();
        if (batches.isEmpty()) System.out.println("No batches found.");
        else batches.forEach(System.out::println);
    }

    private void updateBatch() {
        System.out.print("Enter Batch ID to update: ");
        int id = sc.nextInt(); sc.nextLine();
        Batch existing = batchService.getBatchById(id);
        if (existing == null) { System.out.println("Batch not found."); return; }
        System.out.print("Enter new Batch Name: ");
        existing.setName(sc.nextLine());
        boolean updated = batchService.updateBatch(existing);
        System.out.println(updated ? "Batch updated!" : "Failed to update.");
    }

    private void deleteBatch() {
        System.out.print("Enter Batch ID to delete: ");
        int id = sc.nextInt(); sc.nextLine();
        boolean deleted = batchService.deleteBatch(id);
        System.out.println(deleted ? "Batch deleted!" : "Failed to delete.");
    }

    // ✅ Completed: averages per batch using Student table scores
    public void viewAllBatchCombinedAverages() {
        List<Batch> batches = batchService.getAllBatches();
        if (batches.isEmpty()) {
            System.out.println("No batches found.");
            return;
        }

        System.out.println("\n---- Batch Averages ----");
        for (Batch batch : batches) {
            List<Student> students = studentService.getStudentsByBatchId(batch.getId());
            if (students == null || students.isEmpty()) {
                System.out.println("Batch: " + batch.getName() + " [ID: " + batch.getId() + "] -> No students");
                continue;
            }
            double totalTech = 0, totalComm = 0;
            for (Student s : students) {
                totalTech += s.getTechnicalScore();
                totalComm += s.getCommunicationScore();
            }
            double avgTech = totalTech / students.size();
            double avgComm = totalComm / students.size();

            System.out.printf("Batch: %s [ID: %d] | Avg Technical: %.2f | Avg Communication: %.2f | Students: %d%n",
                    batch.getName(), batch.getId(), avgTech, avgComm, students.size());
        }
    }
}

