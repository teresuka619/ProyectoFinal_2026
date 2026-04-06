/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Services;

import Modelo.Usuario;
import java.util.ArrayList;

/**
 *
 * @author gonza
 */
public class UsuarioService {
    private final ArrayList<Usuario> usuarios = new ArrayList<>();
    private Usuario usuarioIdentificado; // Guarda quién entró

    public boolean login(String nombre, String password) {
        for (Usuario u : usuarios) {
            // Comparación simple de nombre y clave
            if (u.getNombre().equals(nombre) && u.getPassword().equals(password)) {
                usuarioIdentificado = u; // Guardamos al usuario para las valoraciones
                System.out.println("Bienvenido, " + nombre);
                return true;
            }
        }
        System.out.println("Usuario o contraseña incorrectos.");
        return false;
    }

    public Usuario getUsuarioActual() {
        return usuarioIdentificado;
    }
}
