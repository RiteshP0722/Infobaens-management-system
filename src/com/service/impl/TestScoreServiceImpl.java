package com.service.impl;


import java.util.List;

import com.dao.TestScoreDao;
import com.dao.impl.TestScoreDaoImpl;
import com.model.TestScore;
import com.service.TestScoreService;

public class TestScoreServiceImpl  implements TestScoreService{

	 private TestScoreDao testScoreDao = new TestScoreDaoImpl();

	    @Override
	    public boolean addTestScore(TestScore testScore) {
	        return testScoreDao.addTestScore(testScore);
	    }

	    @Override
	    public boolean updateTestScore(TestScore testScore) {
	        return testScoreDao.updateTestScore(testScore);
	    }

	    @Override
	    public boolean deleteTestScore(int scoreId) {
	        return testScoreDao.deleteTestScore(scoreId);
	    }

	    @Override
	    public TestScore getTestScoreById(int scoreId) {
	        return testScoreDao.getTestScoreById(scoreId);
	    }

	    @Override
	    public List<TestScore> getAllTestScores() {
	        return testScoreDao.getAllTestScores();
	    }

	    @Override
	    public List<TestScore> getTestScoresByStudentId(int studentId) {
	        return testScoreDao.getTestScoresByStudentId(studentId);
	    }

	    @Override
	    public List<TestScore> getTestScoresByBatchId(int batchId) {
	        return testScoreDao.getTestScoresByBatchId(batchId);
	    }
}
