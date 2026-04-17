
package vistas;

import dominio.Mesa.Apuesta;
import dominio.Mesa.EstrategiaTipoEfecto;
import dominio.Mesa.Mesa;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public interface VistaMesaCrupier {
    
   public void ocultarTiposApuestas(List<Apuesta> tiposApuesta);
   
   public void mostrarTiposApuestas(List<Apuesta> apuestasHabilitadas);
   
   public void cargarComboEfecto(List<EstrategiaTipoEfecto> opciones);
   
   public void verNumeroDeMesa(int id);
   
   public void mostrarTablaJugadores(DefaultTableModel tablaJugadores);
   
   public void ocultarNumero();
   
   public void mostrarUltimosLanzamientos(String ultimosLanzamientos);
   
   public void mostrarTablaRondas(DefaultTableModel tablaRondas);
   
   public void mostrarNumeroDeRonda(int numero);
   
   public void mostrarBalanceActual(int balanceActual);
   
   public void cargarApuestasEnTablero(List<Apuesta> todasLasApuestas);
   
   public void cargarCantidadTotalApuestas(int cantidad);
   
   public void cargarMontoTotalApuestas(int montoTotalApuestas);
   
   public void cerrarVentana(Mesa mesa);
   
   public void mostrarMensajeDeError(String mensaje,String title);
   
   public void verNumeroGanador(int numero);
    
}
