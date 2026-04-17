
package dominio.Mesa;

import domino.Usuarios.Jugador;
import Exceptiones.ExceptionMesa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import observer.Observable;
import recursos.EventoMesa;


public class Mesa extends Observable {
    
    private static int contadorId = 0;
    private int id;
    private List<Jugador> jugadores = new ArrayList();
    private List<Apuesta> apuestasHabilitadas = new ArrayList();
    private List<Ronda> rondas = new ArrayList();
    private Ronda rondaActual;
    private EstrategiaAgregarApuesta estrategiaAgregarApuesta;
    private int balance;
    private List<Integer>numerosSorteados = new ArrayList();
    private List<Integer> historialBalance = new ArrayList();
    private boolean apuestasBloqueadas;

    
    public Mesa()
    {
        this.contadorId ++;
        this.id = this.contadorId;
        this.balance = 0; 
        actualizarEstadoDeBloqueo(false);
    }
    
    public void setRonda(Ronda ronda)
    {
        this.rondaActual = ronda;
    }
    
    public int getId()
    {
        return this.id;
    };
    
    public List<Apuesta> getApuestasHabilitadas()
    {
        return Collections.unmodifiableList(this.apuestasHabilitadas);
    }
    
    public Ronda getRondaActual()
    {
        return this.rondaActual;
    }
    
    public List<Jugador> getJugadores()
    {
       return Collections.unmodifiableList(this.jugadores);
    }
    
    public List<Integer> getHistorialBalance()
    {
        return Collections.unmodifiableList(this.historialBalance);
    }
    
    public List<Ronda> getRondas()
    {
        return Collections.unmodifiableList(this.rondas);
    }
    
    public int getBalance()
    {
        return this.balance;
    }
    
    public List<Apuesta> getTodasLasApuestas()
    {
        return this.rondaActual.getTodasLasApuestas();
    }
    
    public int getMontoTotalApuestas()
    {
        return this.rondaActual.getMontoTotalApuestas();
    }
    
    public int getNumeroSorteado()
    {
        return this.rondaActual.getNumeroSorteado();
    }
    
    public boolean getApuestasBloqueadas()
    {
        return this.apuestasBloqueadas;
    }
      
    public void setApuestasHabilitadas(List<Apuesta> tiposApuesta)
    {
        this.apuestasHabilitadas = new ArrayList<>(tiposApuesta);
    }
    
    public void setEstrategiaAgregarApuesta(EstrategiaAgregarApuesta e)
    {
        this.estrategiaAgregarApuesta = e;
    }
    
    public void nuevaRonda()
    {
        if(this.rondaActual != null)
        {
            this.rondas.add(this.rondaActual);
            this.rondaActual = new Ronda();
            this.rondaActual.aumentarNumeroDeRonda(this.rondas.size() + 1);
        }
        else
        {
           this.rondaActual = new Ronda();
        }
    }
    
    public void agregarJugador(Jugador jugador) throws ExceptionMesa
    {
        validarJugador(jugador);
        this.jugadores.add(jugador);
        super.avisar(EventoMesa.NUEVO_JUGADOR);
        //avisarVentana(Crupier actualizar lista jugadores)
    }
    
    public void agregarApuesta(Apuesta a) throws ExceptionMesa
    {
        Ronda rondaAnterior = null;
        
        if(!this.rondas.isEmpty())rondaAnterior = this.rondas.get(rondas.size()-1);
        
       this.estrategiaAgregarApuesta.agregarApuesta(a, rondaActual, rondaAnterior);
       
       a.descontarApuesta();
       
       super.avisar(EventoMesa.NUEVA_APUESTA);
       
       //Avisar a ventana (Jugador(actualizar saldo) crupier(actualizar lista jugadores,actualizar las apuestas( tablero,totalApuestas,montoapuestas))
    }
    
    
    public void eliminarJugador(Jugador jugador) throws ExceptionMesa
    {
        validarJugador(jugador);
        this.jugadores.remove(jugador);
        super.avisar(EventoMesa.SALIO_JUGADOR);
        //Avisar ventana  crupier (actualizar lista jugadores)
    }
    
    private void validarJugador(Jugador jugador) throws ExceptionMesa {
        if(jugador == null) throw new ExceptionMesa("Error Jugador null");
    }
    
    public void validarExistenciaJugador(Jugador j) throws ExceptionMesa
    {
        if(this.jugadores.contains(j)) throw new ExceptionMesa("El jugador ya participa de esta mesa");
    }

    @Override
    public String toString() {
        return "Mesa número "+this.id;
    }
    
    public void verificarApuestasJugador(Jugador j) throws ExceptionMesa
    {
        System.out.println(this.rondaActual);
        if(rondaActual.jugadorTieneApuestas(j))
        {
            throw new ExceptionMesa("Hay apuestas pendientes");
        }
    }
    
    public void validarEstadoDeBloqueo() throws ExceptionMesa
    {
        if(this.apuestasBloqueadas)
        {
            throw new ExceptionMesa("No se puede abandonar la mesa con apuestas bloqueadas.");
        }
    }
    
    
    public List<ItemEstadistica> getEstadistica()
    {
        List<ItemEstadistica> estadisticaGeneral = new ArrayList();
        
        for(Apuesta a: this.apuestasHabilitadas)
        {
            List<ItemEstadistica> estadistica = a.calcularEstadistica(numerosSorteados);
            
            if(!estadistica.isEmpty())
            {
                for(ItemEstadistica i:estadistica)
                {
                    estadisticaGeneral.add(i);
                }
            }
        }

        return estadisticaGeneral;
    }
    
    public void realizarSorteo()
    {
       int numeroSorteado = this.rondaActual.sortear(this.numerosSorteados);
       actualizarNumerosSorteados(numeroSorteado);
       actualizarEstadoDeBloqueo(true);
       super.avisar(EventoMesa.SORTEO);
       //avisar a ventanas(jugador(muestra numero,bloquea apuestas ,actualiza estadisticas)crupier(mostrar numero))
    }
    
    private void actualizarNumerosSorteados(int numero)
    {
        this.numerosSorteados.add(numero);
    }
    
    
    public void realizarPago() throws ExceptionMesa
    {
        if(this.apuestasBloqueadas)
        {
          realizarLiquidacion();
          super.avisar(EventoMesa.FINALIZO_RONDA);
          actualizarEstadoDeBloqueo(false);  
        }
        else
        {
            throw new ExceptionMesa("No se realizo el lanzamiento");
        }
 
    }
    
    public void cierreDeMesa()
    {
        realizarLiquidacion();
        actualizarEstadoDeBloqueo(false);
        super.avisar(EventoMesa.CIERRE_DE_MESA);
        limpiarMesa();
    }
   
    private void realizarLiquidacion()
    {
       recogerApuestas();
       int montoTotalLiquidado = this.rondaActual.liquidarApuestas();//Al liquidar apuestas el jugador cuando recibe o se le descuenta un monto recorre las mesas para realizar el metodo avisar
       actualizarBalance(montoTotalLiquidado);
       nuevaRonda(); 
    }
    
    public void transaccionFinalizada()
    {
        super.avisar(EventoMesa.TRANSACCION_REALIZADA);
    }
    
    private void limpiarMesa()
    {

        this.jugadores = new ArrayList();
        this.apuestasHabilitadas = new ArrayList();
        this.rondas = new ArrayList();
        this.estrategiaAgregarApuesta = null;
        this.balance = 0;
        this.numerosSorteados = new ArrayList();
        this.historialBalance = new ArrayList();
      
    }
    

    private void recogerApuestas()
    {
       this.rondaActual.analizarResultados(); 
    }

    private void actualizarBalance(int montoTotalLiquidado) {
        actualizarHistorialBalance();
        this.balance += montoTotalLiquidado;
    }

    private void actualizarHistorialBalance() {
        this.historialBalance.add(this.balance); 
    }

    private void actualizarEstadoDeBloqueo(boolean estado) {
        this.apuestasBloqueadas = estado;
    }
    
    public void validarLanzamientoRealizado() throws ExceptionMesa
    {
        if(!this.apuestasBloqueadas)
        {
            throw new ExceptionMesa("Error. Debe lanzar antes de cerrar la mesa");
        }
    }
    
    public void setEfecto(EstrategiaTipoEfecto e)
    {
        this.rondaActual.setEfecto(e);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Mesa mesa)) {
            return false;
        }

        return this.id == mesa.getId();
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }
    
    public int getNumeroDeRonda()
    {
        return this.rondaActual.getNumeroDeRonda();
    }
    
}
