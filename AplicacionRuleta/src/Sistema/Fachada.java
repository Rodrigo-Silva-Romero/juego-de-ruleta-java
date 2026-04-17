
package Sistema;

import dominio.Mesa.Apuesta;
import dominio.Mesa.Mesa;
import dominio.Mesa.SistemaMesa;
import domino.Usuarios.Crupier;
import domino.Usuarios.Jugador;
import domino.Usuarios.SistemaUsuario;
import domino.Usuarios.Usuario;
import Exceptiones.ExceptionMesa;
import Exceptiones.ExceptionServices;
import Exceptiones.ExceptionUsuario;
import dominio.Mesa.EstrategiaAgregarApuesta;
import dominio.Mesa.EstrategiaTipoEfecto;
import fabricas.FabricaApuestas;
import java.util.List;
import observer.Observable;
import recursos.EventoFachada;
import recursos.TipoUsuario;
import servicios.SistemaServicio;


public class Fachada extends Observable {
    
    private static Fachada instancia = new Fachada();
    
    private SistemaUsuario sistemaUsuario = new SistemaUsuario();
    private SistemaMesa sistemaMesa = new SistemaMesa();
    private SistemaServicio sistemaServicio = new SistemaServicio();
    
    public static Fachada getInstancia() {
        return instancia;
    }
    
    public void agregarJugador(Jugador jugador)
    {
        this.sistemaUsuario.agregarJugador(jugador);
    }
    
        public void agregarCrupier(Crupier crupier)
    {
      
        this.sistemaUsuario.agregarCrupier(crupier); 
     
    };
    
    public void agregarTipoApuesta(Apuesta p)
    {
        this.sistemaMesa.agregarTipoApuesta(p);
    }
    
    public void agregarTipoEfecto(EstrategiaTipoEfecto t)
    {
        this.sistemaMesa.agregarTipoEfecto(t);
    }
    
    public List<Apuesta> getTiposApuesta()
    {
        return this.sistemaMesa.getTiposApuesta();
    }
    
    public List<EstrategiaTipoEfecto> getTiposDeEfecto()
    {
        return this.sistemaMesa.getTiposDeEfecto();
    }
        
    public Usuario loginUsuario(String cedula,String password,TipoUsuario tipo) throws ExceptionUsuario
    {
      
        return this.sistemaUsuario.loginUsuario(cedula, password, tipo);
     
    };
    
    public void logout(Usuario u)
    {
        this.sistemaUsuario.logout(u);
    }
    
    public List<Mesa> getMesasHabilitadas()
    {
        return this.sistemaMesa.getMesasHabilitadas();
    }
    
    //avisar ventana mesasAbiertas(actualizar lista de mesas)
    public void agregarMesa(Mesa nuevaMesa) throws ExceptionMesa
    {
        this.sistemaMesa.agregarMesa(nuevaMesa);
        super.avisar(EventoFachada.NUEVA_MESA);
    }
    
 //avisar ventanaMesasHabiertas
    public void eliminarMesa(Mesa mesa) throws ExceptionMesa
    {
        this.sistemaMesa.cerrarMesa(mesa);
        super.avisar(EventoFachada.SE_CERRO_MESA);
    }
    
    public void eliminarJugadorDeMesas(Jugador jugador) throws ExceptionMesa
    {
        this.sistemaMesa.eliminarJugadorDeMesas(jugador);
    }
    
     public void tieneApuestasPendientes(Jugador jugador) throws ExceptionMesa
     {
         this.sistemaMesa.tieneApuestasPendientes(jugador);
     }
     
     public void apuestasBloqueadasEnMesa(Jugador jugador) throws ExceptionMesa
     {
         this.sistemaMesa.apuestasBloqueadasEnMesa(jugador);
     }
     
     public Usuario getCrupierAdministradorDeMesa(Mesa mesa)
     {
         return this.sistemaUsuario.getCrupierAdministradorDeMesa(mesa);
     }
     
     public FabricaApuestas getFabricaApuestas(int cellCode) throws ExceptionServices
     {
         return this.sistemaServicio.getFabricaApuestas(cellCode);
     }
     
     public EstrategiaAgregarApuesta getEstrategiaAgregarApuesta(int cellCode) throws ExceptionServices
     {
         return this.sistemaServicio.getEstrategiaAgregarApuesta(cellCode);
     }
       
}
