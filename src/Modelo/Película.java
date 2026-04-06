/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author gonza
 */
public class Película {
    public String codigoPelicula;
    private String titulo;
    private String descripcion;
    private int anio;
    
    public int idDirector;
    public int idGenero;
    public double notaMedia;

    // Constructor con datos principales
    public Película(String codigo, String titulo, String descripcion, int anio, int idDirector, int idGenero) {
        this.codigoPelicula = codigo;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.anio = anio;
        this.idDirector = idDirector;
        this.idGenero = idGenero;
    }

    // Getters y Setters (Necesarios para que Java lea y escriba los datos)
    public String getCodigoPelicula() {
        return codigoPelicula; }
    public void setCodigoPelicula(String codigoPelicula) {
        this.codigoPelicula = codigoPelicula; }

    public String getTitulo() {
        return titulo; }
    public void setTitulo(String titulo) {
        this.titulo = titulo; }

    public String getDescripcion() {
        return descripcion; }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion; }

    public int getAnio() {
        return anio; }
    public void setAnio(int anio) {
        this.anio = anio; }

    public int getIdDirector() {
        return idDirector; }
    public void setIdDirector(int idDirector) {
        this.idDirector = idDirector; }

    public int getIdGenero() {
        return idGenero; }
    public void setIdGenero(int idGenero) {
        this.idGenero = idGenero; }

    public double getNotaMedia() {
        return notaMedia; }
    public void setNotaMedia(double notaMedia) {
        this.notaMedia = notaMedia; }

    // Método para mostrar la ficha de la película
    @Override
    public String toString() {
        return "Ficha de Película:\n" +
               "Código: " + codigoPelicula + "\n" +
               "Título: " + titulo + "\n" +
               "Año: " + anio + "\n" +
               "Descripción: " + descripcion;
    }
}
