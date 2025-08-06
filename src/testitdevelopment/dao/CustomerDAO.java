/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testitdevelopment.dao;

import java.sql.*;
import java.util.*;
import testitdevelopment.model.Customer;
import testitdevelopment.config.DatabaseConnection;
import javax.swing.JOptionPane;

/**
 *
 * @author JANE
 */
public class CustomerDAO {
    public static boolean insert(Customer c) {
        String sql = "INSERT INTO Customer VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getKodeCustomer());
            ps.setString(2, c.getNamaCustomer());
            ps.setString(3, c.getAlamatLengkap());
            ps.setString(4, c.getProvinsi());
            ps.setString(5, c.getKota());
            ps.setString(6, c.getKecamatan());
            ps.setString(7, c.getKelurahan());
            ps.setString(8, c.getKodePos());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("❌ Gagal insert customer: " + e.getMessage());
            return false;
        }
    }

    public static List<Customer> getAll() {
        List<Customer> list = new ArrayList<>();
        String sql = "SELECT * FROM Customer";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Customer c = new Customer(
                    rs.getString("kode_customer"),
                    rs.getString("nama_customer"),
                    rs.getString("alamat_lengkap"),
                    rs.getString("provinsi"),
                    rs.getString("kota"),
                    rs.getString("kecamatan"),
                    rs.getString("kelurahan"),
                    rs.getString("kode_pos")
                );
                list.add(c);
            }
        } catch (SQLException e) {
            System.err.println("❌ Gagal ambil data customer: " + e.getMessage());
        }
        return list;
    }

    public static boolean update(Customer c) {
        String sql = "UPDATE Customer SET nama_customer=?, alamat_lengkap=?, provinsi=?, kota=?, kecamatan=?, kelurahan=?, kode_pos=? WHERE kode_customer=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getNamaCustomer());
            ps.setString(2, c.getAlamatLengkap());
            ps.setString(3, c.getProvinsi());
            ps.setString(4, c.getKota());
            ps.setString(5, c.getKecamatan());
            ps.setString(6, c.getKelurahan());
            ps.setString(7, c.getKodePos());
            ps.setString(8, c.getKodeCustomer());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("❌ Gagal update customer: " + e.getMessage());
            return false;
        }
    }

    public static boolean delete(String kodeCustomer) {
        String sql = "DELETE FROM Customer WHERE kode_customer = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kodeCustomer);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "❌ Gagal hapus customer: " + e.getMessage());
            return false;
        }
    }

    public static boolean exists(String kodeCustomer) {
        String sql = "SELECT 1 FROM Customer WHERE kode_customer=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kodeCustomer);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            return false;
        }
    }
}
