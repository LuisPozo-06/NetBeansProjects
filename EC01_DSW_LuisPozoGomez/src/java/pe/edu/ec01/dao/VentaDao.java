package pe.edu.ec01.dao;

import java.sql.*;
import java.util.*;
import pe.edu.ec01.config.ConexionDB;
import pe.edu.ec01.model.Venta;

public class VentaDao {
    public List<Venta> listarVentas() {
        List<Venta> lista = new ArrayList<>();
        String sql = "SELECT v.idVenta, a.nombre AS nombreAsesor, a.dni, " +
                     "b.codigoBici, b.nombreBici, b.stock " +
                     "FROM tb_venta v " +
                     "INNER JOIN tb_asesor a ON v.idAsesor = a.idAsesor " +
                     "INNER JOIN tb_bicicleta b ON v.idBici = b.idBici";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Venta v = new Venta(
                    rs.getInt("idVenta"),
                    rs.getString("nombreAsesor"),
                    rs.getString("dni"),
                    rs.getString("codigoBici"),
                    rs.getString("nombreBici"),
                    rs.getInt("stock")
                );
                lista.add(v);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}
