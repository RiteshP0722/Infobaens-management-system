//package com.service;
//
//import java.util.List;
//
//import com.model.Batch;
//import com.model.Student;
//
//public interface BatchService {
//
//	
//	boolean addBatch(Batch batch);
//    List<Batch> getAllBatches();
//    Batch getBatchById(int id);
//    boolean updateBatch(Batch batch);
//    boolean deleteBatch(int id);
//	static List<Student> getStudentsByBatchId(int id) {
//		// TODO Auto-generated method stub
//		return null;
//	}
//    
//}


package com.service;

import java.util.List;
import com.model.Batch;

public interface BatchService {
    boolean addBatch(Batch batch);
    List<Batch> getAllBatches();
    Batch getBatchById(int id);
    boolean updateBatch(Batch batch);
    boolean deleteBatch(int id);
}

