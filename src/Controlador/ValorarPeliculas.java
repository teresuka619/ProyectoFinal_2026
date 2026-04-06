/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Modelo.Valoración;
import Repositorios.repoValoraciones;
/**
 *
 * @author gonza
 */
public class ValorarPeliculas {
    private final repoValoraciones repoVal = new repoValoraciones();

    public void registrarValoracion(String Nombre_usuarios, String codigo_pelicula, int nota) {
        // Validación de nota (1-5)
        if (nota >= 1 && nota <= 5) {
            Valoración v = new Valoración();
                
            v.setNombre_usuarios(Nombre_usuarios);             
            v.setCodigo_pelicula(codigo_pelicula);
            v.setNota(nota);
            
            repoVal.guardar(v);
            System.out.println("Valoración guardada correctamente.");
        } else {
            System.out.println("Error: La nota debe ser entre 1 y 5.");
        }
    }
}