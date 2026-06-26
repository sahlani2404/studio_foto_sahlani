package photostudio;
import java.sql.Connection;
import java.sql.DriverManager;
public class Koneksi {
    private static Connection conn;
    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                String url = "jdbc:mysql://localhost:3306/studio_foto_sahlani";
                String user = "root";
                String pass = "";
                conn = DriverManager.getConnection(url, user, pass);
                System.out.println("Koneksi berhasil");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
}