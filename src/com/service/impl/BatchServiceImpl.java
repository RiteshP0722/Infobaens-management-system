package com.service.impl;

import java.util.List;
import com.dao.BatchDao;
import com.dao.impl.BatchDaoImpl;
import com.model.Batch;
import com.service.BatchService;

public class BatchServiceImpl implements BatchService {
	
	

	  private BatchDao batchDao = new BatchDaoImpl();

	     
	    public boolean addBatch(Batch batch) {
	        return batchDao.addBatch(batch);
	    }

	     
	    public List<Batch> getAllBatches() {
	        return batchDao.getAllBatches();
	    }

	     
	    public Batch getBatchById(int id) {
	        return batchDao.getBatchById(id);
	    }

	     
	    public boolean updateBatch(Batch batch) {
	        return batchDao.updateBatch(batch);
	    }

	     
	    public boolean deleteBatch(int id) {
	        return batchDao.deleteBatch(id);
	    }
}
