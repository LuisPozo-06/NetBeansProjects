package pe.edu.ec01.dao;

import java.sql.*;
import java.util.*;
import pe.edu.ec01.config.ConexionDB;
import pe.edu.ec01.model.Bicicleta;

public class BicicletaDao {

    public List<Bicicleta> buscarPorStock(int stockIngresado) {
        List<Bicicleta> lista = new ArrayList<>();
        String sql = "SELECT idBici, codigoBici, nombreBici, stock FROM tb_bicicleta WHERE stock <= ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, stockIngresado);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Bicicleta b = new Bicicleta(
                        rs.getInt("idBici"),
                        rs.getString("codigoBici"),
                        rs.getString("nombreBici"),
                        rs.getInt("stock")
                );
                lista.add(b);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}
