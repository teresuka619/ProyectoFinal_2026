/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Película;
import Repositorios.repoPelículas;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author gonza
 */
public class GestionPeliculas {
   // Conexión directa al repositorio
    private repoPelículas repoPelículas = new repoPelículas();
    
    private final List<Película> lista = new ArrayList<>();
    public void altaNuevaPelicula(Película p) {
        if (p.getTitulo() != null && !p.getTitulo().isEmpty()) {
            lista.add(p);
            System.out.println("Película " + p.getTitulo() + " registrada con éxito.");
        }
    }
}
