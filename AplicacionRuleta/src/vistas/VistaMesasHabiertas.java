
package vistas;

import dominio.Mesa.Mesa;
import domino.Usuarios.Jugador;
import java.util.List;

public interface VistaMesasHabiertas {
    
    public void mostrarMesasHabilitadas(List<Mesa> mesasHabilitadas);
    
    public void abrirMesa(Mesa mesa, Jugador jugador);
    
    public void mostrarMensajeDeError(String mensaje,String title);
    
    public void desconectarse();
    
    public void cerrarVentana();
    
}
