package dao;

import model.Transaksi;
import util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransaksiDAO {

	// read
    public List<Transaksi> getAllTransaksi() {
        List<Transaksi> list = new ArrayList<>();
        String query = "SELECT t.id, t.tanggal, t.pelanggan_id, t.total_bayar, p.nama AS nama_pelanggan " +
                       "FROM transaksi t " +
                       "JOIN pelanggan p ON t.pelanggan_id = p.id";
        
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                list.add(new Transaksi(
                    rs.getInt("id"),
                    rs.getString("tanggal"),
                    rs.getInt("pelanggan_id"),
                    rs.getString("nama_pelanggan"),
                    rs.getDouble("total_bayar")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // create
    public void addTransaksi(Transaksi transaksi) {
        String query = "INSERT INTO transaksi (tanggal, pelanggan_id, total_bayar) VALUES (?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setString(1, transaksi.getTanggal());
            ps.setInt(2, transaksi.getPelangganId());
            ps.setDouble(3, transaksi.getTotalBayar());
            ps.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // update
    public void updateTransaksi(Transaksi transaksi) {
        String query = "UPDATE transaksi SET tanggal=?, pelanggan_id=?, total_bayar=? WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setString(1, transaksi.getTanggal());
            ps.setInt(2, transaksi.getPelangganId());
            ps.setDouble(3, transaksi.getTotalBayar());
            ps.setInt(4, transaksi.getId());
            ps.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //delete
    public void deleteTransaksi(int id) {
        String query = "DELETE FROM transaksi WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setInt(1, id);
            ps.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}