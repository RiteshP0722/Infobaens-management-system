package com.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.dao.BatchDao;
import com.model.Batch;
import com.util.DBConnection;

public class BatchDaoImpl implements BatchDao {

	
	private Connection con;

    public BatchDaoImpl() {
        con = DBConnection.getConnection();
    }

    
    public boolean addBatch(Batch batch) {
        String sql = "INSERT INTO batch (batch_name) VALUES (?)";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, batch.getName());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error adding batch: " + e.getMessage());
        }
        return false;
    }

     
    public List<Batch> getAllBatches() {
        List<Batch> list = new ArrayList<>();
        String sql = "SELECT * FROM batch";
        try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Batch b = new Batch(rs.getInt("batch_id"), rs.getString("batch_name"));
                list.add(b);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching batch: " + e.getMessage());
        }
        return list;
    }

     
    public Batch getBatchById(int id) {
        String sql = "SELECT * FROM batch WHERE batch_id = ?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                return new Batch(rs.getInt("batch_id"), rs.getString("batch_name"));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching batch: " + e.getMessage());
        }
        return null;
    }

     
    public boolean updateBatch(Batch batch) {
        String sql = "UPDATE batch SET batch_name = ? WHERE batch_id = ?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, batch.getName());
            pst.setInt(2, batch.getId());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error updating batch: " + e.getMessage());
        }
        return false;
    }

     
    public boolean deleteBatch(int id) {
        String sql = "DELETE FROM batch WHERE batch_id = ?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error deleting batch: " + e.getMessage());
        }
        return false;
    }
	
}
