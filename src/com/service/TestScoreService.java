package com.service;

import java.util.List;

import com.model.TestScore;

public interface TestScoreService {

	 
	 
	  boolean addTestScore(TestScore testScore);
	    boolean updateTestScore(TestScore testScore);
	    boolean deleteTestScore(int scoreId);
	    TestScore getTestScoreById(int scoreId);
	    List<TestScore> getAllTestScores();
	    List<TestScore> getTestScoresByStudentId(int studentId);
	    List<TestScore> getTestScoresByBatchId(int batchId);
	}