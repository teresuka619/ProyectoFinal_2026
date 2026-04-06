/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Película;
import Repositorios.repoPelículas;
import java.util.List;

/**
 *
 * @author gonza
 */
public class ConsultaPeliculas {
    // Instanciamos el repositorio correctamente
    private repoPelículas repoPelis = new repoPelículas();
    
    // 1. Filtrar por género
    public void filtrarPorGenero(java.sql.Connection con, String generoBuscado) {
        // Llamada correcta al método del repositorio
        List<Película> todas = repoPelis.obtenerTodas(con); 
        
        System.out.println("Resultados para el género: " + generoBuscado);

        for (Película p : todas) {
            // Usamos los nombres de métodos que definiste en tu modelo
            if (p.getIdGenero() == generoBuscado) {
                System.out.println("- " + p.getTitulo() + " (" + p.getAnio() + ")");
            }
        }
    }

    // 2. Ver ficha de película
    public void verFicha(java.sql.Connection con, String codigo) {
        List<Película> todas = repoPelis.obtenerTodas(con);
        
        for (Película p : todas) {
            // El proyecto pide buscar por el código de la película
            if (p.getCodigoPelicula().equals(codigo)) {
                System.out.println("-FICHA DE PELÍCULA-");
                System.out.println("Título: " + p.getTitulo());
                System.out.println("Director: " + p.getIdDirector()); 
                System.out.println("Sinopsis: " + p.getDescripcion());
                return;
            }
        }
        System.out.println("No se encontró ninguna película con el código: " + codigo);
    }
}

