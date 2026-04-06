/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectofinal_2026;

import Conexiones.conexionBD;
import Controlador.ConsultaPeliculas;
import Controlador.GestionPeliculas;
import Services.UsuarioService;
import java.util.Scanner;

/**
 *
 * @author gonza
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        conexionBD conexion = new conexionBD();
        conexion.tenerConexion();
        
        UsuarioService usuarioServicio = new UsuarioService();
        ConsultaPeliculas consulta = new ConsultaPeliculas();
        
        // 1. LOGIN OBLIGATORIO (Requisito del proyecto)
        System.out.println("--- GESTIÓN FAMILIAR DE PELÍCULAS ---");
        System.out.print("Usuario: ");
        String nombre = sc.nextLine();
        System.out.print("Contraseña: ");
        String contraseña = sc.nextLine();

        if (usuarioServicio.login(nombre, contraseña))
            do {
                // 2. MENÚ PRINCIPAL (Requisito del proyecto)
                System.out.println("\n--- MENÚ PRINCIPAL ---");
                System.out.println("1.- Gestionar películas");
                System.out.println("2.- Valorar películas");
                System.out.println("3.- Consultar películas");
                System.out.println("4.- Salir");
                System.out.print("Seleccione una opción: ");
                
                int opcion = sc.nextInt();
                sc.nextLine(); 

                switch (opcion) {
                    case 1:
                        GestionPeliculas.mostrarMenuGestion(sc, conexion);
                        break;
                    case 2:
                        // Aquí llamarías a ValorarPeliculas
                        break;
                    case 3:
                        // Ejecutar la consulta que arreglamos antes
                        System.out.print("Introduce el género a buscar: ");
                        String genero = sc.nextLine();
                        // Pasamos null si aún no tienes la conexión BD configurada
                        consulta.filtrarPorGenero(null, genero); 
                        break;
                }
            } while (opcion != 4);
        } else {
            System.out.println("Acceso denegado.");
        }
    }
    }
}
    

