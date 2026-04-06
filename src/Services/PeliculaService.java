/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Services;

import Modelo.Película;
import Repositorios.repoPelículas;

/**
 *
 * @author gonza
 */
public class PeliculaService {
    private repoPelículas repoPelículas;
    public boolean altaPeliculaCompleta(Película p) {
        
        // 1. Validaciones de datos obligatorios según el proyecto 
        if (!validarCamposObligatorios(p)) {
            return false;
        }

        // 2. Validación de lógica: El año de producción debe ser coherente [cite: 8]
        if (p.getAnio() < 1895 || p.getAnio() > 2026) {
            System.out.println("Servicio: Año de producción no válido.");
            return false;
        }

        // 3. Guardado en el repositorio 
        repoPelículas.guardar(p);
        System.out.println("Servicio: Película '" + p.getTitulo() + "' registrada con todos sus datos.");
        return true;
    }

    private boolean validarCamposObligatorios(Película p) {
        // El proyecto exige guardar: código, título, descripción, año, género, 
        // nacionalidad, director, actores e idioma 
        if (p.getCodigoPelicula() == null || p.getTitulo() == null || p.getIdDirector() == null) {
            System.out.println("Servicio: Faltan datos esenciales de la película.");
            return false;
        }
        return true;
    }
}