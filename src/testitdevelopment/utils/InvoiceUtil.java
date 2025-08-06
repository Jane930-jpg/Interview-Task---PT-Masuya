/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testitdevelopment.utils;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import testitdevelopment.config.DatabaseConnection;

/**
 *
 * @author JANE
 */
public class InvoiceUtil {
    public static String generateInvoiceNumber() {
        String prefix = "INV";
        String tanggal = new SimpleDateFormat("yyyyMM").format(new Date());
        int nomorUrut = 1;

        String sql = "SELECT MAX(RIGHT(no_invoice, 4)) AS max_nomor FROM TransaksiHeader WHERE FORMAT(tanggal, 'yyyyMM') = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
             
            ps.setString(1, tanggal);
            ResultSet rs = ps.executeQuery();
            if (rs.next() && rs.getString("max_nomor") != null) {
                nomorUrut = Integer.parseInt(rs.getString("max_nomor")) + 1;
            }
        } catch (Exception e) {
            System.err.println("❌ Gagal generate invoice: " + e.getMessage());
        }

        return String.format("%s/%s/%04d", prefix, tanggal, nomorUrut);
    }
}
