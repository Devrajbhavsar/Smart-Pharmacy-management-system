package com.pharmacy.dao;

import com.pharmacy.model.Medicine;
import com.pharmacy.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class MedicineDAO {
    public void addMedicine(Medicine med) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO medicines(name,batch,expiry,price,quantity) VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, med.getName());
            ps.setString(2, med.getBatch());
            ps.setString(3, med.getExpiry());
            ps.setDouble(4, med.getPrice());
            ps.setInt(5, med.getQuantity());
            ps.executeUpdate();
            System.out.println("Medicine Added!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
