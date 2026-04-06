/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Services;

import Modelo.Valoración;
import Repositorios.repoValoraciones;
import com.sun.jdi.connect.spi.Connection;
import java.util.List;

/**
 *
 * @author gonza
 */
public class ValoracionService {
    private final repoValoraciones repoVal = new repoValoraciones();
    public boolean procesarNuevaValoracion(Connection con, Valoración v) {
        
        // 1. Regla de negocio: Nota obligatoria entre 1 y 5 
        if (v.getNota() < 1 || v.getNota() > 5) {
            System.out.println("Servicio: La nota debe estar entre 1 y 5.");
            return false;
        }

        // 2. Regla de negocio: Validar que no haya valorado ya esta película 
        if (yaHaValorado(con, v.getNombre_usuarios(), v.getCodigo_pelicula())) {
            System.out.println("Servicio: El usuario ya ha valorado esta película anteriormente.");
            return false;
        }

        // 4. Si todo es correcto, guardar en la base de datos [cite: 3]
        repoVal.guardar(con, v);
        System.out.println("Servicio: Valoración registrada para " + v.getCodigo_pelicula());
        return true;
    }

    private boolean yaHaValorado(Connection con, String usuario, String codPeli) {
        // Obtenemos todas las valoraciones para comprobar duplicados
        List<Valoración> todas = repoVal.obtenerTodas((java.sql.Connection) con);
        for (Valoración val : todas) {
            if (val.getNombre_usuarios().equals(usuario) && 
                val.getCodigo_pelicula().equals(codPeli)) {
                return true;
            }
        }
        return false;
    }
}
