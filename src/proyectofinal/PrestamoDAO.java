package proyectofinal;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class PrestamoDAO {
    private final String URL = "jdbc:mysql://localhost:3306/biblioteca";
    private final String USER = "root";
    private final String PASSWORD = "40252334"; 

    public Connection getConexion() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Llama a sp_prestar. Devuelve: OK, NO_EXISTE, NO_DISPONIBLE o ERROR
    public String prestar(int codigoMaterial, String solicitante) {
        String sql = "{CALL sp_prestar(?, ?, ?)}";
        try (Connection con = getConexion();
             CallableStatement cs = con.prepareCall(sql)) {
            cs.setInt(1, codigoMaterial);
            cs.setString(2, solicitante);
            cs.registerOutParameter(3, Types.VARCHAR);
            cs.execute();
            return cs.getString(3);
        } catch (Exception e) {
            System.out.println("Error al prestar: " + e.getMessage());
            return "ERROR";
        }
    }

    // Llama a sp_devolver. Devuelve: OK, SIN_PRESTAMO o ERROR
    public String devolver(int codigoMaterial) {
        String sql = "{CALL sp_devolver(?, ?)}";
        try (Connection con = getConexion();
             CallableStatement cs = con.prepareCall(sql)) {
            cs.setInt(1, codigoMaterial);
            cs.registerOutParameter(2, Types.VARCHAR);
            cs.execute();
            return cs.getString(2);
        } catch (Exception e) {
            System.out.println("Error al devolver: " + e.getMessage());
            return "ERROR";
        }
    }

    // Llama a sp_listar_prestamos. Cada fila: ID, Material, Solicitante, Fecha, Estado
    public List<Object[]> listarPrestamos() {
        List<Object[]> lista = new ArrayList<>();
        String sql = "{CALL sp_listar_prestamos()}";
        try (Connection con = getConexion();
             CallableStatement cs = con.prepareCall(sql);
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(new Object[]{
                    rs.getInt("id"),
                    rs.getString("material"),
                    rs.getString("solicitante"),
                    rs.getDate("fecha_prestamo"),
                    rs.getString("estado")
                });
            }
        } catch (Exception e) {
            System.out.println("Error al listar préstamos: " + e.getMessage());
        }
        return lista;
    }
}