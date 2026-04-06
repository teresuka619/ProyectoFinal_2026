/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repositorios;

import Modelo.Actor;
import java.sql.Connection;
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
public class repoActores {
    
    public void insertarActor(Connection con, Actor a){
         String sql = "INSERT INTO actores (nombre, codigo_pelicula, nombre_actores) VALUES (?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, a.getNombre());
            ps.setString(2, a.getPeliculaActor());
            ps.setString(3, a.getNombre_actores());
            
            ps.executeUpdate();
            System.out.println("Película guardada correctamente.");
        } catch (SQLException e) {
            System.out.println("Error al insertar película: " + e.getMessage());
        }
    }
    public List<Actor> obtenerActores(Connection con) {
     List<Actor> Lista = new ArrayList<>();
        String sql = "SELECT * FROM actores";
        try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Actor a = new Actor(
                    rs.getString("nombre"),
                    rs.getString("codigo_peliculas"),
                    rs.getString("nombre_actores")
                );
                Lista.add(a);
            }
        } catch (SQLException e
                ) {
            System.out.println("Error al listar: " + e.getMessage());
        }
        return Lista;
    }
}
