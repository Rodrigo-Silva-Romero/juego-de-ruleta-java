
package vistas;

import dominio.Mesa.Apuesta;
import dominio.Mesa.Mesa;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public interface VistaMesaJugador {
    
    public void mostrarMensajeDeError(String mensaje,String title);
    
    public void ocultarTiposApuestas(List<Apuesta> tiposApuesta);

    public void mostrarTiposApuestas(List<Apuesta> apuestasHabilitadas);
    
    public void verNumeroDeMesa(int id);
    
    public void reanudarApuestas();
    
    public void ocultarNumero();
    
    public void mostrarTablaRondas(DefaultTableModel tablaRondas);
    
    public void mostrarSaldoJugador(int saldo);
    
    public void mostrarNumeroDeRonda(int numero);
    
    public void mostrarTablaEstadisticas(DefaultTableModel tablaEstadisticas);
    
    public void verNombreJugador(String nombreCompleto);
    
    public void cerrarVentana(Mesa mesa);
    
    public void setApuestaPanel(int code, int monto);
    
    public void verNumeroGanador(int numero);
    
    
}
