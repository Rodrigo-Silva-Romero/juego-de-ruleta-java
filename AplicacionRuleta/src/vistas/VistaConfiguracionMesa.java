
package vistas;

import dominio.Mesa.Apuesta;
import dominio.Mesa.Mesa;
import java.util.List;

public interface VistaConfiguracionMesa {
    
    public void cargarListaTipoDeApuesta(List<Apuesta> opciones);
    public void abrirMesa(Mesa mesa);
    public void mostrarMensajeDeError(String mensaje);
    
}
