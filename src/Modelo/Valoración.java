/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author gonza
 */
public class Valoración {
    public String nombre_usuarios;
    public String codigo_pelicula;
    public int notaPelicula;
    
    // Constructor con datos principales
    public Valoración(String nombre_usuarios, String codigo_pelicula, int notaPelicula) {
        this.nombre_usuarios = nombre_usuarios;
        this.codigo_pelicula = codigo_pelicula;
        this.notaPelicula = notaPelicula;
    }

    // Getters y Setters (Necesarios para que Java lea y escriba los datos)
    public String getNombre_usuarios() {
        return nombre_usuarios;
    }
    public void setNombre_usuarios(String nombre_usuarios) {
        this.nombre_usuarios = nombre_usuarios;
    }
    
    public String getCodigo_pelicula() {
        return codigo_pelicula;
    }
    public void setCodigo_pelicula(String codigo_pelicula){
        this.codigo_pelicula = codigo_pelicula;
    }
    
    public int getNota() {
        return notaPelicula;
    }
    public void setNota(int notaPelicula){
        this.notaPelicula= notaPelicula;
    }
    
    // Método para mostrar la ficha de las valoraciones
    @Override
    public String toString() {
        return "Ficha de Valoración:\n" +
               "Nombre del usuario: " + nombre_usuarios + "\n" +
               "Código de la película: " + codigo_pelicula + "\n";
    }
}
