package dao.impl;

import dao.TransaksiDAO;
import model.Transaksi;
import util.DatabaseConnection;
import util.AlertHelper;
import java.sql.*;
import java.util.*;

public class TransaksiDAOImpl implements TransaksiDAO {

    @Override
    public List<Transaksi> getAll() {
        List<Transaksi> list = new ArrayList<>();
        String sql = "SELECT t.id, t.jumlah, t.total_harga, t.tanggal, p.nama, b.nama_barang " +
                     "FROM transaksi t " +
                     "JOIN pelanggan p ON t.pelanggan_id = p.pelanggan_id " +
                     "JOIN barang b ON t.barang_id = b.id";
                     
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Transaksi(
                    rs.getInt(1),
                    rs.getInt(2),
                    rs.getDouble(3), 
                    rs.getString(4), 
                    rs.getString(5), 
                    rs.getString(6)  
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void add(int pid, int bid, int jml, double total, String tgl) {
        String sql = "INSERT INTO transaksi (pelanggan_id, barang_id, jumlah, total_harga, tanggal) VALUES (?,?,?,?,?)";        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, pid); 
            ps.setInt(2, bid); 
            ps.setInt(3, jml); 
            ps.setDouble(4, total); 
            ps.setString(5, tgl);
            ps.executeUpdate();            
        } catch (SQLException e) { 
            AlertHelper.showError("Transaksi Gagal", e.getMessage()); 
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM transaksi WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ps.executeUpdate();
            
        } catch (SQLException e) { 
            AlertHelper.showError("Gagal Hapus Transaksi", e.getMessage()); 
        }
    }
}