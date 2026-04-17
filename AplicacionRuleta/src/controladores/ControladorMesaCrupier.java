
package controladores;

import Exceptiones.ExceptionMesa;
import Sistema.Fachada;
import dominio.Mesa.Apuesta;
import dominio.Mesa.EstrategiaTipoEfecto;
import dominio.Mesa.Mesa;
import dominio.Mesa.Ronda;
import domino.Usuarios.Jugador;
import java.util.List;
import presentacion.MesaCrupierTableBuilder;
import vistas.VistaMesaCrupier;

public class ControladorMesaCrupier {
    
    private VistaMesaCrupier vista;
    private Fachada fachada;
    private Mesa mesa;
    private MesaCrupierTableBuilder tableBuilder;
    
    public ControladorMesaCrupier(VistaMesaCrupier vista,Mesa mesa)
    {
        this.vista = vista;
        this.fachada = Fachada.getInstancia();
        this.mesa = mesa;
        this.tableBuilder = new MesaCrupierTableBuilder();
    }
    
    public void iniciarPrimeraRonda() {
        this.mesa.setRonda(null);
        this.mesa.nuevaRonda();
    }
    
    public void habilitarMesa() {
        try
        {
          this.fachada.agregarMesa(this.mesa);
        }
        catch(ExceptionMesa em)
        {
            vista.mostrarMensajeDeError(em.getMessage(), "Error al habilitar mesa");
        }

    }
    
    public void ocultarTiposApuestas() {
        List<Apuesta> tiposApuesta = this.fachada.getTiposApuesta();
        vista.ocultarTiposApuestas(tiposApuesta);
    }
    
    public void mostrarTiposApuestas()
    {
        vista.mostrarTiposApuestas(this.mesa.getApuestasHabilitadas());
    }
    
    public void cargarComboEfecto() 
    {
       List<EstrategiaTipoEfecto> efectos = this.fachada.getTiposDeEfecto();
       vista.cargarComboEfecto(efectos);
    }
    
    public void mostrarNumeroMesa()
    {
        vista.verNumeroDeMesa(this.mesa.getId());
    }
    
    public void actualizarMesa()
    {
        ocultarNumeroGanador();
        actualizarListaLanzamientos();
        actualizarTablaRondas();
        actualizarNumeroRonda();
        actualizarBalance();
        actualizarApuestas();
    }
    
    public void actualizarTablaJugadores()
    {
        List<Jugador> jugadores = this.mesa.getJugadores();
        vista.mostrarTablaJugadores(this.tableBuilder.construirTablaJugadores(jugadores));
        
    }
    
    private void ocultarNumeroGanador()
    {
        vista.ocultarNumero();
    }
    
    private void actualizarListaLanzamientos()
    {
        List<Ronda>rondas = this.mesa.getRondas();
        vista.mostrarUltimosLanzamientos(this.tableBuilder.construirUltimosLanzamientos(rondas));
    }
    
    private void actualizarTablaRondas()
    {
        List<Integer>historialBalance = this.mesa.getHistorialBalance();
        List<Ronda>rondasEfectuadas = this.mesa.getRondas();
        vista.mostrarTablaRondas(this.tableBuilder.construirTablaRondas(historialBalance, rondasEfectuadas));
    }
    
    private void actualizarNumeroRonda()
    {
        int numero = this.mesa.getNumeroDeRonda();
        vista.mostrarNumeroDeRonda(numero);
    }
    
    private void actualizarBalance()
    {
       int balance = this.mesa.getBalance();
       vista.mostrarBalanceActual(balance);
    }
    
    public void actualizarApuestas()
    {
        actualizarTableroApuestas();
        actualizarTotalApuestas();
        actualizarMontoTotalApuestas();
    }
    
    private void actualizarTableroApuestas() {
        vista.cargarApuestasEnTablero(this.mesa.getTodasLasApuestas());
    }
    
    private void actualizarTotalApuestas() {
        vista.cargarCantidadTotalApuestas(this.mesa.getTodasLasApuestas().size());
    }
    
    private void actualizarMontoTotalApuestas() {
        vista.cargarMontoTotalApuestas(this.mesa.getMontoTotalApuestas());
    }
    
    public void cerrarSesion() {
        this.fachada.logout(this.fachada.getCrupierAdministradorDeMesa(this.mesa));
    }
    
    public void cerrarMesa() {
       try
       {
          validarEstadoDeBloqueo();
          this.mesa.cierreDeMesa();
          cerrarSesion();
          this.fachada.eliminarMesa(this.mesa);
          vista.cerrarVentana(this.mesa);
       }
       catch(ExceptionMesa em)
       {
          vista.mostrarMensajeDeError(em.getMessage(), "Error al cerrar mesa");
       }
    }
    
    private void validarEstadoDeBloqueo() throws ExceptionMesa {
        this.mesa.validarLanzamientoRealizado();
    }
    
    public void ejecutarSorteo(EstrategiaTipoEfecto tipoEfecto) {
         setEfectoSorteo(tipoEfecto);
         this.mesa.realizarSorteo();
    }
    
    private void setEfectoSorteo(EstrategiaTipoEfecto tipo)
    {
       this.mesa.setEfecto(tipo); 
    }
    
    public void ejecutarPago(){
        try
        {
          this.mesa.realizarPago();
        }
        catch(ExceptionMesa em)
        {
            vista.mostrarMensajeDeError(em.getMessage(), "Error al pagar");
        }

    }
    
    public void actualizarNumeroGanador()
    {
        vista.verNumeroGanador(this.mesa.getNumeroSorteado());
    }
}
