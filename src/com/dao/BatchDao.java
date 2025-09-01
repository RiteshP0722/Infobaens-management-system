package com.dao;

import java.util.List;

import com.model.Batch;

public interface BatchDao {
	
	 boolean addBatch(Batch batch);
	    List<Batch> getAllBatches();
	    Batch getBatchById(int id);
	    boolean updateBatch(Batch batch);
	    boolean deleteBatch(int id);

}
