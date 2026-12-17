package classes;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class JDBC {

    private static final String URL = "jdbc:mysql://localhost:3306/test";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";

    private boolean sukses;
    private String message;

    // 13.2 Membuka koneksi ke database
    private Connection connect() throws SQLException {
        try {
            // Connector/J 8+ memakai nama ini (nama lama: com.mysql.jdbc.Driver)
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL tidak ditemukan, cek dependency di pom.xml");
        }
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    // 13.2 Menjalankan INSERT / UPDATE / DELETE.
    // Tanda ? diisi lewat params -> aman dari SQL injection.
    // try-with-resources menutup koneksi otomatis (pengganti disconnect()).
    public void runQuery(String sql, Object... params) {
        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }
            int result = ps.executeUpdate();
            sukses = true;
            message = "info: " + result + " rows affected";
        } catch (SQLException e) {
            sukses = false;
            message = e.getMessage();
        }
    }

    // 13.3 Fetching data: hasil dipindah ke List<Barang> sebelum koneksi ditutup
    public List<Barang> getDaftarBarang() {
        List<Barang> list = new ArrayList<>();
        try (Connection con = connect();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT id, nama FROM barang ORDER BY id")) {
            while (rs.next()) {
                list.add(new Barang(rs.getInt("id"), rs.getString("nama")));
            }
            sukses = true;
            message = "DB connected";
        } catch (SQLException e) {
            sukses = false;
            message = e.getMessage();
        }
        return list;
    }

    // 14.2 Mengambil satu barang berdasarkan id (untuk mengisi form edit).
    // Hasilnya null jika id tidak ditemukan.
    public Barang getBarangById(int id) {
        Barang barang = null;
        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement("SELECT id, nama FROM barang WHERE id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    barang = new Barang(rs.getInt("id"), rs.getString("nama"));
                }
            }
            sukses = true;
            message = "DB connected";
        } catch (SQLException e) {
            sukses = false;
            message = e.getMessage();
        }
        return barang;
    }

    public boolean isSukses() {
        return sukses;
    }

    public String getMessage() {
        return message;
    }
}
