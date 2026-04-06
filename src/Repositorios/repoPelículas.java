/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repositorios;

import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import Modelo.Película;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import java.sql.SQLException;

/**
 *
 * @author gonza
 */
public class repoPelículas {
private final List<Película> lista = new ArrayList<>();
    // Método para INSERTAR una película
    public void insertarPelicula(Connection con, Película p) {
        String sql = "INSERT INTO peliculas (codigoPelicula, titulo, descripcion, anio, id_director, id_genero) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getCodigoPelicula());
            ps.setString(2, p.getTitulo());
            ps.setString(3, p.getDescripcion());
            ps.setInt(4, p.getAnio());
            ps.setInt(5, p.getIdDirector());
            ps.setInt(6, p.getIdGenero());
            
            ps.executeUpdate();
            System.out.println("Película guardada correctamente.");
        } catch (SQLException e) {
            System.out.println("Error al insertar película: " + e.getMessage());
        }
    }

    // Método para LISTAR todas las películas (para la opción 4 del menú)
    public List<Película> obtenerTodas(Connection con) {
        List<Película> lista = new ArrayList<>();
        String sql = "SELECT * FROM peliculas";
        try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Película p = new Película(
                    rs.getString("codigoPelicula"),
                    rs.getString("titulo"),
                    rs.getString("descripcion"),
                    rs.getInt("anio"),
                    rs.getInt("id_director"),
                    rs.getInt("id_genero")
                );
                lista.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }
    public void guardar(Película p) {
        try {
            lista.add(p);
            System.out.println("Película almacenada en el repositorio.");
        } catch (Exception e) {
            System.out.println("Error al guardar en el repositorio: " + e.getMessage());
        }
    }
}
