/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testitdevelopment.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import testitdevelopment.config.DatabaseConnection;
import testitdevelopment.model.Product;

/**
 *
 * @author JANE
 */
public class ProductDAO {
    public static boolean isKodeProdukExist(String kode) {
        String sql = "SELECT 1 FROM Produk WHERE kode_produk = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, kode);
            ResultSet rs = stmt.executeQuery();
            return rs.next(); // true jika ada
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean insert(Product p) {
        String sql = "INSERT INTO Produk (kode_produk, nama_produk, harga, stok) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getKodeProduk());
            stmt.setString(2, p.getNamaProduk());
            stmt.setDouble(3, p.getHarga());
            stmt.setInt(4, p.getStok());
            stmt.executeUpdate();
            return true;
        } catch (Exception e) {
            System.err.println("Gagal insert: " + e.getMessage());
            return false;
        }
    }

    public static List<Product> getAll() {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM Produk";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Product(
                    rs.getString("kode_produk"),
                    rs.getString("nama_produk"),
                    rs.getDouble("harga"),
                    rs.getInt("stok")
                ));
            }
        } catch (Exception e) {
            System.err.println("Gagal ambil produk: " + e.getMessage());
        }
        return list;
    }
    
    public static boolean update(Product p) {
        try (Connection conn = DatabaseConnection.getConnection()) {
        String sql = "UPDATE produk SET nama_produk=?, harga=?, stok=? WHERE kode_produk=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, p.getNamaProduk());
        ps.setDouble(2, p.getHarga());
        ps.setInt(3, p.getStok());
        ps.setString(4, p.getKodeProduk());

        return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean delete(String kodeProduk) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "DELETE FROM produk WHERE kode_produk = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, kodeProduk);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

}
