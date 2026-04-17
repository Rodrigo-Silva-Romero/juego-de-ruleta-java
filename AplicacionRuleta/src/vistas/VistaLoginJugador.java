
package vistas;

import domino.Usuarios.Jugador;

public interface VistaLoginJugador {
    
    public void unirseAmesa(Jugador jugador);
    
    public void mostrarMensajeDeError(String mensaje);
    
}
