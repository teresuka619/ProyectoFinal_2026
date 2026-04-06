/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author gonza
 */
public class Actor {
    //Variables de la clase
    public String nombre;
    
    //Foraneas de otras relaciones y clases
    public String codigo_pelicula;
    public String nombre_actores;
    
    //Constructor con datos principales
    public Actor(String nombre, String codigo_pelicula, String nombre_actores){
        this.nombre = nombre;
        this.codigo_pelicula = codigo_pelicula;
        this.nombre_actores = nombre_actores;
    }
    
    //Getters
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
   
    public String getPeliculaActor(){
        return codigo_pelicula;
    }
    public void setPeliculaActor(String codigo_pelicula) {
        this.codigo_pelicula = codigo_pelicula;
    }
    
    public String getNombre_actores() {
        return nombre_actores;
    }
    public void setNombre_actores(String nombre_actores) {
        this.nombre_actores = nombre_actores;
    }
    
    // Método para mostrar la ficha del actor
    @Override
    public String toString() {
        return "Ficha de Actor:\n" +
               "Nombre: " + nombre + "\n";
    }
}
