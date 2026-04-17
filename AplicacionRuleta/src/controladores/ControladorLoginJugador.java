
package controladores;

import Exceptiones.ExceptionUsuario;
import Sistema.Fachada;
import domino.Usuarios.Jugador;
import recursos.TipoUsuario;
import vistas.VistaLoginJugador;

public class ControladorLoginJugador {
    
    private VistaLoginJugador vista;
    private Fachada fachada;
    
    public ControladorLoginJugador(VistaLoginJugador vista)
    {
        this.vista = vista;
        this.fachada = Fachada.getInstancia();
    }
    
    
    public void realizarLogin(String cedula, String password) {
       
        try
        {
            Jugador jugador = (Jugador)fachada.loginUsuario(cedula, password,TipoUsuario.Jugador);
            vista.unirseAmesa(jugador);
        }
        catch(ExceptionUsuario eu)
        {
           vista.mostrarMensajeDeError(eu.getMessage()); 
        }
    }
}
