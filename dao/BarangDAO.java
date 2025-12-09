package dao;

import model.Barang;
import util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BarangDAO {

	//read
    public List<Barang> getAllBarang() {
        List<Barang> list = new ArrayList<>();
        String query = "SELECT * FROM barang";
        
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                list.add(new Barang(
                    rs.getInt("id"),
                    rs.getString("nama_barang"),
                    rs.getDouble("harga_satuan"),
                    rs.getInt("stok")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // create
    public void addBarang(Barang barang) {
        String query = "INSERT INTO barang (nama_barang, harga_satuan, stok) VALUES (?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setString(1, barang.getNamaBarang());
            ps.setDouble(2, barang.getHargaSatuan());
            ps.setInt(3, barang.getStok());
            ps.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    //update
    public void updateBarang(Barang barang) {
        String query = "UPDATE barang SET nama_barang=?, harga_satuan=?, stok=? WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setString(1, barang.getNamaBarang());
            ps.setDouble(2, barang.getHargaSatuan());
            ps.setInt(3, barang.getStok());
            ps.setInt(4, barang.getId());
            ps.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    // delete
    public void deleteBarang(int id) {
        String query = "DELETE FROM barang WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setInt(1, id);
            ps.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}