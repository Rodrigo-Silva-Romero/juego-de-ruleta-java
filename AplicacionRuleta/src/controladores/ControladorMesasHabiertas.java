
package controladores;

import Exceptiones.ExceptionMesa;
import Sistema.Fachada;
import dominio.Mesa.Mesa;
import domino.Usuarios.Jugador;
import java.util.List;
import vistas.VistaMesasHabiertas;

public class ControladorMesasHabiertas {
    
    private VistaMesasHabiertas vista;
    private Fachada fachada;
    private Jugador jugador;
    
    public ControladorMesasHabiertas (VistaMesasHabiertas vista,Jugador jugador)
    {
        this.vista = vista;
        this.fachada = Fachada.getInstancia();
        this.jugador = jugador;
    }
    
    public void cargarLista() {
        
        List<Mesa> mesasHabilitadas = this.fachada.getMesasHabilitadas();
        vista.mostrarMesasHabilitadas(mesasHabilitadas);
    }
    
    public void iniciarMesa(Mesa mesa)
    {
        if(mesa != null)
        {
         jugar(mesa);   
        }
        else
        {
           vista.mostrarMensajeDeError("Debe Seleccionar una mesa","Conexión incorrecta"); 
        }
    }
    
    private void jugar(Mesa mesa) {
        try
        {
          validarJugadorEnMesa(mesa);
          vista.abrirMesa(mesa, jugador);
        }
        catch(ExceptionMesa em)
        {
            vista.mostrarMensajeDeError(em.getMessage(),"Conexión incorrecta");
        }
    }
    
    private void validarJugadorEnMesa(Mesa mesa) throws ExceptionMesa {
        mesa.validarExistenciaJugador(jugador);
    }
    
    public void desconectarse() {
        try
        {
            if(!validarApuestasBloqueadasEnMesa())
            {
               if(!validarApuestasPendientes())
                {
                    this.fachada.eliminarJugadorDeMesas(this.jugador);
                    cerrarSesion();
                    vista.cerrarVentana();
                }  
                
            } 
        }
        catch(ExceptionMesa em)
        {
            System.out.println(em.getMessage());
        }
 
    }
    
    private boolean validarApuestasPendientes() {
        try
        {
            fachada.tieneApuestasPendientes(jugador);
            return false;
        }
        catch(ExceptionMesa em)
        {
           vista.mostrarMensajeDeError(em.getMessage(),"Error al desconectar");
           return true;
        }
    }
    
    private boolean validarApuestasBloqueadasEnMesa() {
        try
        {
            fachada.apuestasBloqueadasEnMesa(jugador);
            return false;
        }
        catch(ExceptionMesa em)
        {
           vista.mostrarMensajeDeError(em.getMessage(),"Error al desconectar");
           return true;
        }
    }
    
    private void cerrarSesion() {
        fachada.logout(this.jugador);
    }
    
    
}
