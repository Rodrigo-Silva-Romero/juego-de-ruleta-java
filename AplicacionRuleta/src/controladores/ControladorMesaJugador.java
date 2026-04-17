
package controladores;

import Exceptiones.ExceptionFabricaApuestas;
import Exceptiones.ExceptionMesa;
import Exceptiones.ExceptionServices;
import Exceptiones.ExceptionUsuario;
import Sistema.Fachada;
import dominio.Mesa.Apuesta;
import dominio.Mesa.Mesa;
import dominio.Mesa.Ronda;
import domino.Usuarios.Jugador;
import fabricas.FabricaApuestas;
import java.util.List;
import presentacion.CalculadorApuestaJugador;
import presentacion.MesaJugadorTableBuilder;
import vistas.VistaMesaJugador;

public class ControladorMesaJugador {
    
    private VistaMesaJugador vista;
    private Fachada fachada;
    private Jugador jugador;
    private Mesa mesa;
    private CalculadorApuestaJugador calculadorApuesta;
    private MesaJugadorTableBuilder tableBuilder;
    
    public ControladorMesaJugador(VistaMesaJugador vista,Jugador jugador,Mesa mesa)
    {
        this.vista = vista;
        this.fachada = Fachada.getInstancia();
        this.jugador = jugador;
        this.mesa = mesa;
        this.calculadorApuesta = new CalculadorApuestaJugador();
        this.tableBuilder = new MesaJugadorTableBuilder();
    }
    
    public void unirseMesaJugador() {
        try
        {
           this.mesa.agregarJugador(this.jugador);
           this.jugador.agregarNuevaMesa(this.mesa);
        }
        catch(ExceptionMesa em)
        {
            vista.mostrarMensajeDeError(em.getMessage(), "Error al unirse a la mesa");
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
    
    public void mostrarNumeroMesa()
    {
        vista.verNumeroDeMesa(this.mesa.getId());
    }
    
    public void actualizarMesa()
    {
        desbloquearApuestas();
        ocultarNumeroGanador();
        actualizarTablaRondas();
        actualizarNumeroRonda();
        actualizarEstadisticas();
    }
    
    public void desbloquearApuestas()
    {
        vista.reanudarApuestas();
    }
    
    private void ocultarNumeroGanador()
    {
        vista.ocultarNumero();
    }
    
    private void actualizarTablaRondas()
    {
        List<Ronda>rondasEfectuadas = this.mesa.getRondas();
        vista.mostrarTablaRondas(this.tableBuilder.construirTablaRondas(rondasEfectuadas, this.jugador));
    }
    
    public void actualizarSaldoJugador()
    {
       vista.mostrarSaldoJugador(this.jugador.getSaldo()); 
    }
    
    private void actualizarNumeroRonda()
    {
        int numero = this.mesa.getNumeroDeRonda();
        vista.mostrarNumeroDeRonda(numero);
    }
    
    public void actualizarEstadisticas() {
        vista.mostrarTablaEstadisticas(this.tableBuilder.construirTablaEstadisticas(this.mesa.getEstadistica()));
    }
    
    public void mostrarNombreJugador()
    {
        vista.verNombreJugador(this.jugador.getNombreCompleto());
    }
    
    public Jugador abandonar(){

        try
        {
          validarEstadoDeBloqueoApuestas();
          validarApuestasPendientes();
          this.mesa.eliminarJugador(this.jugador);
          this.jugador.eliminarMesa(this.mesa);
          vista.cerrarVentana(this.mesa);
          return this.jugador;
        }
        catch(ExceptionMesa em)
        {
            vista.mostrarMensajeDeError(em.getMessage(), "Error al cerrar mesa");
        }

        return null;
    }
    
    private void validarApuestasPendientes() throws ExceptionMesa {
        this.mesa.verificarApuestasJugador(jugador);
    }
    
    private void validarEstadoDeBloqueoApuestas() throws ExceptionMesa {
        this.mesa.validarEstadoDeBloqueo();
    }
    
    
    public void validarSaldoDisponibleJugador(int montoApuesta) throws ExceptionUsuario
    {
        this.jugador.validarSaldoDisponible(montoApuesta);
    }
    
    public void procesarNuevaApuesta(int universalCellCode, String cantFicha1, String cantFicha5, String cantFicha10, String cantFicha50, String cantFicha100)
    {
        int montoApuesta = this.calculadorApuesta.calcularMontoTotal(cantFicha1, cantFicha5, cantFicha10, cantFicha50, cantFicha100);

        if(montoApuesta <= 0)
        {
            vista.mostrarMensajeDeError("Debe ingresar una cantidad valida de fichas.", "Error al agregar apuesta");
            return;
        }

        setNuevaApuesta(universalCellCode, montoApuesta);
    }

    public void setNuevaApuesta(int universalCellCode,int montoApuesta)
    {
        try
         {
            validarSaldoDisponibleJugador(montoApuesta);//metodo que valida que el usuario tenga el saldo suficiente para realizar la a puesta  
            realizarNuevaApuesta(universalCellCode,montoApuesta);//se agrega la a puesta teniendo en cuenta las validaciones internas
            vista.setApuestaPanel(universalCellCode, montoApuesta); 
        }
        catch(ExceptionUsuario eu)
        {
            vista.mostrarMensajeDeError(eu.getMessage(), "Error al agregar apuesta"); 
        }
        catch(ExceptionServices es)
        {
            vista.mostrarMensajeDeError(es.getMessage(), "Error al agregar apuesta");
        }
        catch(ExceptionMesa em)
        {
            vista.mostrarMensajeDeError(em.getMessage(),"Error al agregar apuesta"); 
        }
        catch(ExceptionFabricaApuestas efp)
        {
            vista.mostrarMensajeDeError(efp.getMessage(), "Error al agregar apuesta"); 
        }
    }
    
    public void realizarNuevaApuesta(int cellCode, int monto) throws ExceptionServices, ExceptionMesa, ExceptionFabricaApuestas
    {
        setEstrategiaAgregarApuesta(cellCode);
        agregarApuesta(cellCode,monto);
    }
    
    private void setEstrategiaAgregarApuesta(int cellCode) throws ExceptionServices {
        this.mesa.setEstrategiaAgregarApuesta(this.fachada.getEstrategiaAgregarApuesta(cellCode));
    }
    
    private void agregarApuesta( int cellCode, int monto) throws ExceptionServices, ExceptionMesa, ExceptionFabricaApuestas {
        FabricaApuestas fabrica = this.fachada.getFabricaApuestas(cellCode);
        this.mesa.agregarApuesta(fabrica.crearApuesta(this.jugador, monto, cellCode));
    }
    
    public void actualizarNumeroGanador()
    {
        vista.verNumeroGanador(this.mesa.getNumeroSorteado());
    }
            
}
