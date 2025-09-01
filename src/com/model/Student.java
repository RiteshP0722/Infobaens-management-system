//package com.model;
//
//public class Student {
//	 
//	 private int id;
//	    private String name;
//	    private String batchId;
//	    private double technicalScore;
//	    private double communicationScore;
//
//	    public Student() {}
//
//	    public Student(int id, String name, String batchId, double technicalScore, double communicationScore) {
//	        this.id = id;
//	        this.name = name;
//	        this.batchId = batchId;
//	        this.technicalScore = technicalScore;
//	        this.communicationScore = communicationScore;
//	    }
//
//	    public Student(String name, String batchId, double technicalScore, double communicationScore) {
//	        this.name = name;
//	        this.batchId = batchId;
//	        this.technicalScore = technicalScore;
//	        this.communicationScore = communicationScore;
//	    }
//
//	    public Student(String name, String batchId) {
//	        this.name = name;
//	        this.batchId = batchId;
//	    }
//	    
//	    // Getters and Setters
//	    public int getId() {
//	        return id;
//	    }
//
//	    public void setId(int id) {
//	        this.id = id;
//	    }
//
//	    public String getName() {
//	        return name;
//	    }
//
//	    public void setName(String name) {
//	        this.name = name;
//	    }
//
//	    public String getBatchId() {
//	        return batchId;
//	    }
//
//	    public void setBatchId(String batchId) {
//	        this.batchId = batchId;
//	    }
//
//	    public double getTechnicalScore() {
//	        return technicalScore;
//	    }
//
//	    public void setTechnicalScore(double technicalScore) {
//	        this.technicalScore = technicalScore;
//	    }
//
//	    public double getCommunicationScore() {
//	        return communicationScore;
//	    }
//
//	    public void setCommunicationScore(double communicationScore) {
//	        this.communicationScore = communicationScore;
//	    }
//
//	    @Override
//	    public String toString() {
//	        return "Student ID: " + id +
//	               ", Name: " + name +
//	               ", Batch ID: " + batchId +
//	               ", Technical Score: " + technicalScore +
//	               ", Communication Score: " + communicationScore;
//	    }
//}



package com.model;

public class Student {

    private int id;
    private String name;
    private int batchId;              // ✅ int for FK
    private double technicalScore;
    private double communicationScore;

    public Student() {}

    public Student(int id, String name, int batchId, double technicalScore, double communicationScore) {
        this.id = id;
        this.name = name;
        this.batchId = batchId;
        this.technicalScore = technicalScore;
        this.communicationScore = communicationScore;
    }

    public Student(String name, int batchId, double technicalScore, double communicationScore) {
        this.name = name;
        this.batchId = batchId;
        this.technicalScore = technicalScore;
        this.communicationScore = communicationScore;
    }

    public Student(String name, int batchId) {
        this.name = name;
        this.batchId = batchId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getBatchId() { return batchId; }
    public void setBatchId(int batchId) { this.batchId = batchId; }

    public double getTechnicalScore() { return technicalScore; }
    public void setTechnicalScore(double technicalScore) { this.technicalScore = technicalScore; }

    public double getCommunicationScore() { return communicationScore; }
    public void setCommunicationScore(double communicationScore) { this.communicationScore = communicationScore; }

    @Override
    public String toString() {
        return "Student ID: " + id +
               ", Name: " + name +
               ", Batch ID: " + batchId +
               ", Technical Score: " + technicalScore +
               ", Communication Score: " + communicationScore;
    }
}

