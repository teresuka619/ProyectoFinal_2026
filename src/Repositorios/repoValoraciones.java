/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repositorios;

import Modelo.Usuario;
import Modelo.Valoración;
import com.sun.jdi.connect.spi.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author gonza
 */
public class repoValoraciones {
    private List<Valoración> lista = new ArrayList<>();
    public void insertaValoración(java.sql.Connection con, Valoración v) {
        String sql = "INSERT INTO valoración (nombre_usuarios, codigo_pelicula) VALUES (?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, v.getNombre_usuarios());
            ps.setString(2, v.getCodigo_pelicula());
            ps.executeUpdate();
            System.out.println("Valoración guardada correctamente.");
        } catch (SQLException e) {
            System.out.println("Error al insertar valoración: " + e.getMessage());
        }
    }
    // Método para LISTAR todas las valoraciones.
    public List<Valoración> obtenerTodas(java.sql.Connection con) {
        List<Valoración> lista = new ArrayList<>();
        String sql = "SELECT * FROM valoración";
        try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Valoración v = new Valoración(
                    rs.getString("nombre_usuarios"),
                    rs.getString("codigo_pelicula"),
                    rs.getInt("nota")
                );
                lista.add(v);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }
    public void guardar(Valoración v) {
        try {
            lista.add(v);
            System.out.println("Valoración almacenada en el repositorio.");
        } catch (Exception e) {
            System.out.println("Error al guardar en el repositorio: " + e.getMessage());
        }
    }
}
