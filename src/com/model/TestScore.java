//package com.model;
//
//import java.sql.Date;
//
//public class TestScore {
//	private int id;
//    private int studentId;
//    private String testType;
//    private double score;
//    private Date testDate;
//
//    public TestScore() {
//    }
//    
//    public TestScore(int studentId, String testType, double score, Date testDate) {
//       
//    	this.studentId = studentId;
//        this.testType = testType;
//        this.score = score;
//        this.testDate = testDate;
//    }
//
//    public TestScore(int id, int studentId, String testType, double score, Date testDate) {
//        this.id = id;
//        this.studentId = studentId;
//        this.testType = testType;
//        this.score = score;
//        this.testDate = testDate;
//    }
//
//	public int getId() {
//		return id;
//	}
//
//	public void setId(int id) {
//		this.id = id;
//	}
//
//	public int getStudentId() {
//		return studentId;
//	}
//
//	public void setStudentId(int studentId) {
//		this.studentId = studentId;
//	}
//
//	public String getTestType() {
//		return testType;
//	}
//
//	public void setTestType(String testType) {
//		this.testType = testType;
//	}
//
//	public double getScore() {
//		return score;
//	}
//
//	public void setScore(double score) {
//		this.score = score;
//	}
//
//	public Date getTestDate() {
//		return testDate;
//	}
//
//	public void setTestDate(Date testDate) {
//		this.testDate = testDate;
//	}
//
//	@Override
//	public String toString() {
//		return "TestScore [id=" + id + ", studentId=" + studentId + ", testType=" + testType + ", score=" + score
//				+ ", testDate=" + testDate + "]";
//	}
//
//
//
//}


package com.model;

import java.sql.Date;

public class TestScore {

    private int scoreId;    // ✅ primary key (was 'id')
    private int studentId;
    private int batchId;    // ✅ needed because DAO queries by batch
    private String testType;   // "Technical" / "Communication"
    private double score;
    private Date testDate;

    public TestScore() {}

    public TestScore(int scoreId, int studentId, int batchId, String testType, double score, Date testDate) {
        this.scoreId = scoreId;
        this.studentId = studentId;
        this.batchId = batchId;
        this.testType = testType;
        this.score = score;
        this.testDate = testDate;
    }

    public TestScore(int studentId, int batchId, String testType, double score, Date testDate) {
        this.studentId = studentId;
        this.batchId = batchId;
        this.testType = testType;
        this.score = score;
        this.testDate = testDate;
    }

    public int getScoreId() { return scoreId; }
    public void setScoreId(int scoreId) { this.scoreId = scoreId; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public int getBatchId() { return batchId; }
    public void setBatchId(int batchId) { this.batchId = batchId; }

    public String getTestType() { return testType; }
    public void setTestType(String testType) { this.testType = testType; }

    public double getScore() { return score; }
    public void setScore(double score) { this.score = score; }

    public Date getTestDate() { return testDate; }
    public void setTestDate(Date testDate) { this.testDate = testDate; }

    @Override
    public String toString() {
        return "TestScore [scoreId=" + scoreId + ", studentId=" + studentId +
               ", batchId=" + batchId + ", testType=" + testType +
               ", score=" + score + ", testDate=" + testDate + "]";
    }
}

