
package dominio.Mesa;

import domino.Usuarios.Jugador;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import recursos.MontoTotal;


public class Ronda {
    
    private int numeroRonda;
    private int liquidacion;
    private int recoleccion;
    private int montoTotalApuestas;
    private int numeroSorteado;
    private Efecto efecto;
    private List<Apuesta> apuestasGanadoras = new ArrayList();
    private List<Apuesta> apuestasPerdedoras = new ArrayList();
    private List<Apuesta> todasLasApuestas = new ArrayList();
    
    public Ronda()
    {
        this.numeroRonda = 1;
        this.montoTotalApuestas = 0;
        this.liquidacion = 0;
        this.recoleccion = 0;
        this.efecto = new Efecto();
    }
    
    public void aumentarNumeroDeRonda(int numero)
    {
        this.numeroRonda = numero;
    }
    
    public void setApuesta(Apuesta a)
    {
        this.todasLasApuestas.add(a);
        this.montoTotalApuestas += a.getMonto();
    }
    
    public void setEfecto(EstrategiaTipoEfecto e)
    {
        this.efecto.setEfecto(e);
    }
    
    public List<Apuesta> getTodasLasApuestas()
    {
        return Collections.unmodifiableList(this.todasLasApuestas);
    }
    
    public List<Apuesta> getApuestasPerdedoras()
    {
        return Collections.unmodifiableList(this.apuestasPerdedoras);
    }
    
    public int getNumeroSorteado()
    {
        return this.numeroSorteado;
    }
    
    public int getMontoTotalApuestas()
    {
        return this.montoTotalApuestas;
    }
    
    public int getRecoleccion()
    {
        return this.recoleccion;
    }
    
    public int getLiquidacion()
    {
        return this.liquidacion;
    }
    
    public int getNumeroDeRonda()
    {
        return this.numeroRonda;
    }
    public boolean jugadorTieneApuestas(Jugador j)
    {
        for(Apuesta a:this.todasLasApuestas)
        {
            if(a.getJugador().equals(j))
            {
                return true;
            }
        }
        
        return false;
    }
    
    public int sortear(List<Integer> numerosSorteados)
    {
        int numero = efecto.realizarEfecto(numerosSorteados, getNumerosApuestaDirecta());
        this.numeroSorteado = numero;
        return this.numeroSorteado;
    }
    
    
    private List<Integer> getNumerosApuestaDirecta()
    {
        List<Integer> numerosApuestaDirecta = new ArrayList();
        
        for(Apuesta a:this.todasLasApuestas)
        {
            int code = a.getUniversalCellCode();
            
            if(code > 0 && code <= 36)
            {
                if(!numerosApuestaDirecta.contains(code))
                {
                    numerosApuestaDirecta.add(code);
                }
            }
        }
        return numerosApuestaDirecta;
    }
    
    public List<Apuesta> getApuestasColor()
    {
        List<Apuesta> apuestasColor = new ArrayList();
        
        for(Apuesta a:this.todasLasApuestas)
        {
            int code = a.getUniversalCellCode();
            
            if(code >= 43 && code <= 44)
            {
              apuestasColor.add(a);
            }
        }
        return apuestasColor;
    }
    
    public void analizarResultados()
    {
        for(Apuesta a:this.todasLasApuestas)
        {
            if(a.validarApuestaGanadora(this.numeroSorteado))
            {
                this.apuestasGanadoras.add(a);
            }
            else
            {
                this.apuestasPerdedoras.add(a);
            }
        }
    }
    
    public int liquidarApuestas()
    {
        
        for(Apuesta a: this.apuestasGanadoras)
        {
            this.liquidacion += a.pagar();
            
        }
        
        for(Apuesta a: this.apuestasPerdedoras)
        {
            this.recoleccion += a.getMonto();    
        }
        
        return this.recoleccion - this.liquidacion;
    }
    
    public int getMontoApuestasJugador(Jugador j,MontoTotal tipo)
    {
       List<Apuesta>apuestas = new ArrayList();
       
       if(tipo == MontoTotal.General){apuestas = this.todasLasApuestas;}
       if(tipo == MontoTotal.Ganado){apuestas = this.apuestasGanadoras;}
       if(tipo == MontoTotal.Perdido){apuestas = this.apuestasPerdedoras;}
        
       return calcularMonto(j,apuestas,tipo);
    }

    private int calcularMonto(Jugador j, List<Apuesta> apuestas,MontoTotal tipo) {
       int total = 0;
       
       if(tipo == MontoTotal.Ganado)
       {
         for(Apuesta a:apuestas)
         {
            if(a.getJugador().equals(j))
            {
               total+= a.getMontoTotalGanado();
            }
          }    
       }
       else
       {
         for(Apuesta a:apuestas)
         {
            if(a.getJugador().equals(j))
            {
               total+= a.getMonto();
            }
          }   
       }

       
       return total;
    }
    

    
}
