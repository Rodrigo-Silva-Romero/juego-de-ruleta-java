
package dominio.Mesa;

import domino.Usuarios.Jugador;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class  Apuesta {
    
    protected List<Integer> valoresCodeApuesta = new ArrayList();
    protected Jugador jugador;
    protected int monto;
    protected int universalCellCode;
    protected int montoTotalGanado;
    
        public Apuesta()
    {
           
    }
    
    public Apuesta(Jugador jugador,int monto,int code)
    {
        this.jugador = jugador;
        this.monto = monto;
        this.universalCellCode = code;
           
    }
    
    public List<Integer> getValoresCodeApuesta()
    {
        return Collections.unmodifiableList(this.valoresCodeApuesta);
    }
    
    public void setMontoTotalGanado(int monto)
    {
       this.montoTotalGanado = monto; 
    }
    
    public int getMontoTotalGanado()
    {
       return this.montoTotalGanado; 
    }
    
    public Jugador getJugador()
    {
        return this.jugador;
    }
    
    public int getUniversalCellCode()
    {
        return this.universalCellCode;
    }
    
    public int getMonto()
    {
        return this.monto;
    }
    
     abstract public void descontarApuesta();
    
    abstract public int pagar();
    
    abstract public boolean validarApuestaGanadora(int numeroSorteado);
    
    abstract public List<ItemEstadistica> calcularEstadistica(List<Integer> numerosSorteados);
    
    
   
    
}
