
package dominio.Mesa;

import domino.Usuarios.Jugador;
import Exceptiones.ExceptionMesa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SistemaMesa {
    private List<Mesa> mesasHabilitadas = new ArrayList();
    private List<Apuesta> tiposApuesta = new ArrayList();
    private List<EstrategiaTipoEfecto> tiposDeEfecto = new ArrayList();
    
    
    public List<Mesa> getMesasHabilitadas()
    {
        return Collections.unmodifiableList(this.mesasHabilitadas);
    }
    
    public List<Apuesta> getTiposApuesta()
    {
        return Collections.unmodifiableList(this.tiposApuesta);
    }
    
    public List<EstrategiaTipoEfecto> getTiposDeEfecto()
    {
        return Collections.unmodifiableList(this.tiposDeEfecto);
    }
    
    public void agregarMesa(Mesa nuevaMesa) throws ExceptionMesa
    {
        if(nuevaMesa != null)
        {
           this.mesasHabilitadas.add(nuevaMesa);
        }
        else
        {
            throw new ExceptionMesa("Error al agregar mesa. Objeto Null");
        }

    }
    
    public void agregarTipoApuesta(Apuesta p)
    {
        this.tiposApuesta.add(p);
    }
    
    public void agregarTipoEfecto(EstrategiaTipoEfecto t)
    {
        this.tiposDeEfecto.add(t);
    }
    
    public void cerrarMesa(Mesa mesa) throws ExceptionMesa
    {
        if(mesa != null)
        {
           this.mesasHabilitadas.remove(mesa);
        }
        else
        {
            throw new ExceptionMesa("Error al eliminar mesa. Objeto Null");
        }
        
    }
    
    public void eliminarJugadorDeMesas(Jugador jugador) throws ExceptionMesa
    {
        for(Mesa m: this.mesasHabilitadas)
        {
            m.eliminarJugador(jugador);
        }
        
    }
    
    public void tieneApuestasPendientes(Jugador jugador) throws ExceptionMesa
    {
        for(Mesa m:this.mesasHabilitadas)
        {
            if(m.getJugadores().contains(jugador))
            {
              m.verificarApuestasJugador(jugador);     
            }

        }
    }
    
    public void apuestasBloqueadasEnMesa(Jugador jugador) throws ExceptionMesa
    {
        for(Mesa m:this.mesasHabilitadas)
        {
            if(m.getJugadores().contains(jugador))
            {
              if(m.getApuestasBloqueadas())throw new ExceptionMesa("No puedes salir si hay apuestas bloqueadas en alguna mesa.");    
            }

        }
    }

    
}
