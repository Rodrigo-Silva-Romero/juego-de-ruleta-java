
package vistas;

import domino.Usuarios.Crupier;

public interface VistaLoginCrupier {
    
    public void iniciarMesa(Crupier crupier);
    
    public void mostrarMensajeDeError(String mensaje);
    
}
