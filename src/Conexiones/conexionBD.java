/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Conexiones;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author gonza
 */
public class conexionBD {
     public Connection tenerConexion() {
        Connection con = null;
        try {
            String url = "jdbc:mysql://localhost:3306/proyectofinal2026"; 
            String user = "root";
            String pass = "";

            con = DriverManager.getConnection(url, user, pass);
            System.out.println(" Java se ha conectado a la Base de Datos.");
            
        } catch (Exception e) {
            System.out.println(" ERROR: No se pudo conectar. Revisa el nombre de la BD.");
            System.out.println(e.getMessage());
        }
        return con;
    }
}

