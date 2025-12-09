package dao;

import model.Akun;
import util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AkunDAO {

    // validasi login
    public boolean validateLogin(String username, String password) {
        String query = "SELECT * FROM akun WHERE username = ? AND password = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setString(1, username);
            ps.setString(2, password);
            
            ResultSet rs = ps.executeQuery();
            return rs.next(); // true jika data ditemukan
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    //  read all
    public List<Akun> getAllAkun() {
        List<Akun> list = new ArrayList<>();
        String query = "SELECT * FROM akun";
        
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                list.add(new Akun(
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getString("nama"),
                    rs.getString("email")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // create
    public void addAkun(Akun akun, String password) {
        String query = "INSERT INTO akun (username, password, nama, email) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setString(1, akun.getUsername());
            ps.setString(2, password); // password dari input field
            ps.setString(3, akun.getNama());
            ps.setString(4, akun.getEmail());
            
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // update
    public void updateAkun(Akun akun, String password) {
        // cek ingin mengubah password atau tidak
        boolean updatePassword = (password != null && !password.isEmpty());
        
        String query = "UPDATE akun SET username = ?, nama = ?, email = ?" 
                     + (updatePassword ? ", password = ?" : "") 
                     + " WHERE id = ?";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setString(1, akun.getUsername());
            ps.setString(2, akun.getNama());
            ps.setString(3, akun.getEmail());
            
            if (updatePassword) {
                ps.setString(4, password);
                ps.setInt(5, akun.getId());
            } else {
                ps.setInt(4, akun.getId());
            }
            
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // delete
    public void deleteAkun(int id) {
        String query = "DELETE FROM akun WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}