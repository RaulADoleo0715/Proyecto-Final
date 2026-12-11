import java.sql.*;
import java.util.*;

public class ProductoDAO {
    private Connection con = Conexion.get().getCon();

    // --- Consultas ---
    public boolean existe(int id) {
        String sql =
            "SELECT 1 " +
            "FROM productos " +
            "WHERE idProducto = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeQuery().next();
        } catch (SQLException e) { return false; }
    }

    public List<Producto> listar() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM productos";
        try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Producto(
                    rs.getInt("idProducto"),
                    rs.getString("NombreProducto"),
                    rs.getString("MarcaProducto"),
                    rs.getString("CategoriaProducto"),
                    rs.getInt("PrecioProducto"),
                    rs.getInt("StockProducto")
                ));
            }
        } catch (SQLException e) { }
        return lista;
    }

    // --- Cambios ---
    public boolean insertar(Producto p) {
        String sql =
            "INSERT INTO productos " +
            "    (idProducto, NombreProducto, MarcaProducto, CategoriaProducto, PrecioProducto, StockProducto) " +
            "VALUES " +
            "    (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getId());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getMarca());
            ps.setString(4, p.getCategoria());
            ps.setInt(5, p.getPrecio());
            ps.setInt(6, p.getStock());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    public boolean actualizar(Producto p, int idAnterior) {
        String sql =
            "UPDATE productos " +
            "SET idProducto        = ?, " +
            "    NombreProducto    = ?, " +
            "    MarcaProducto     = ?, " +
            "    CategoriaProducto = ?, " +
            "    PrecioProducto    = ?, " +
            "    StockProducto     = ? " +
            "WHERE idProducto = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getId());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getMarca());
            ps.setString(4, p.getCategoria());
            ps.setInt(5, p.getPrecio());
            ps.setInt(6, p.getStock());
            ps.setInt(7, idAnterior);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    public boolean eliminar(int id) {
        String sql =
            "DELETE FROM productos " +
            "WHERE idProducto = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }
}