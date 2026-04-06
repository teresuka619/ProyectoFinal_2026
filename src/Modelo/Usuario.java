/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author gonza
 */
public class Usuario {
    //Variables de la clase
    private String nombre;
    private String email;
    private String password;
    //Foraneas que necesitamos
    public String nombre_usuarios = nombre;
    public String codigo_pelicula;

    // Constructor vacío
    public Usuario() {}

    // Constructor con datos
    public Usuario(String nombre, String email, String password, String nombre_usuarios, String codigo_pelicula) {
        this.nombre = nombre;
        this.email = email;
        this.password = password;
        this.nombre_usuarios = nombre_usuarios;
        this.codigo_pelicula = codigo_pelicula;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getNombre_usuarios () {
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
    
     // Método para mostrar la ficha de la película
    @Override
    public String toString() {
        return "Ficha de Usuario:\n" +
               "Nombre: " + nombre + "\n" +
               "Email: " + email + "\n" +
               "Contraseña: " + password + "\n";           
    }
}