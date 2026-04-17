
package dominio.Mesa;

import domino.Usuarios.Jugador;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class Docena extends Apuesta {

    public Docena(Jugador jugador, int monto, int code) {
        super(jugador, monto, code);
    }
    
    public Docena() {
        
        Integer[] arrayValores = {40,41,42};
        super.valoresCodeApuesta = Arrays.asList(arrayValores);
    }

    @Override
    public int pagar() {
        int premio = (super.monto * 3)+ super.monto;
        super.setMontoTotalGanado(premio);
        super.jugador.setMontoGanado(premio);
        return premio;
    }
    
    @Override
    public void descontarApuesta() {
        super.jugador.descontarApuesta(monto);
    }

    @Override
    public boolean validarApuestaGanadora(int numeroSorteado) {
        
        if(super.universalCellCode == 40)
        {
            return salioPrimeraDocena(numeroSorteado);
        }
        
        if(super.universalCellCode == 41)
        {  
            return salioSegundaDocena(numeroSorteado);
        }
        
        if(super.universalCellCode == 42)
        {  
            return salioTerceraDocena(numeroSorteado);
        }
        
        return false;
    }

    private boolean salioPrimeraDocena(int numero) {
        return numero >= 1 && numero <= 12;
    }
    
    private boolean salioSegundaDocena(int numero) {
        return numero >= 13 && numero <= 24;
    }
    
    private boolean salioTerceraDocena(int numero) {
        return numero >= 25 && numero <= 36;
    }

    @Override
    public String toString() {
        return "Docena";
    }

    public List<ItemEstadistica> calcularEstadistica(List<Integer> numerosSorteados) {
        
        int cantPrimeraDocena = 0;
        int cantSegundaDocena = 0;
        int cantTerceraDocena = 0;
        int cantRondas = numerosSorteados.size();
        
        List<ItemEstadistica> estadisticaDocena = new ArrayList();
        
        for(int numSorteado : numerosSorteados)
        {
            if(numSorteado >= 1 && numSorteado <= 12) cantPrimeraDocena++;
            
            if(numSorteado >= 13 && numSorteado <= 24) cantSegundaDocena++; 
            
            if(numSorteado >= 25 && numSorteado <= 36) cantTerceraDocena++; 
        }
        
        if(cantPrimeraDocena !=0)
        {
             int ocurrencia = Math.round((100 * cantPrimeraDocena) / cantRondas);
             estadisticaDocena.add(new ItemEstadistica("Primera Docena",Integer.toString(ocurrencia)));
        }
        
        if(cantSegundaDocena !=0)
        {
             int ocurrencia = Math.round((100 * cantSegundaDocena) / cantRondas);
             estadisticaDocena.add(new ItemEstadistica("Segunda Docena",Integer.toString(ocurrencia)));
        }
        
        if(cantTerceraDocena !=0)
        {
             int ocurrencia = Math.round((100 * cantTerceraDocena) / cantRondas);
             estadisticaDocena.add(new ItemEstadistica("Tercera Docena",Integer.toString(ocurrencia)));
        }
        
        return estadisticaDocena;

    }
    
    
}
