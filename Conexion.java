import java.sql.*;
import javax.swing.JOptionPane;

public class Conexion {
    private static Conexion instancia;
    private Connection con;

    private Conexion() {
        String url =
            "jdbc:sqlserver://localhost:1433;" +
            "databaseName=TareaLogin;" +
            "user=sa;" +
            "password=TuClave123;" +
            "encrypt=true;" +
            "trustServerCertificate=true";
        try {
            con = DriverManager.getConnection(url);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error de conexion: " + e.getMessage());
        }
    }

    public static Conexion get() {
        if (instancia == null) instancia = new Conexion();
        return instancia;
    }

    public Connection getCon() {
        return con;
    }
}
