import java.sql.*;

public class MahasiswaDAO {

    public void insert(Mahasiswa mhs) {
        String sql = "INSERT INTO mahasiswa (nama, nim, jurusan) VALUES (?, ?, ?)";

        try (Connection conn = Database.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, mhs.nama);
            stmt.setString(2, mhs.nim);
            stmt.setString(3, mhs.jurusan);

            stmt.executeUpdate();
            System.out.println("Data mahasiswa berhasil ditambahkan!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void read() {
        String sql = "SELECT * FROM mahasiswa";

        try (Connection conn = Database.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("nama") + " | " +
                    rs.getString("nim") + " | " +
                    rs.getString("jurusan")
                );
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM mahasiswa WHERE id=?";

        try (Connection conn = Database.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

            System.out.println("Data berhasil dihapus!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}