
package dominio.Mesa;

import domino.Usuarios.Jugador;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;


public class Directa extends Apuesta {


    public Directa(Jugador jugador, int monto, int code) {
        super(jugador, monto, code);
    }
    
    public Directa() {
        Integer[] arrayValores = {0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31,32,33,34,35,36};
        super.valoresCodeApuesta = Arrays.asList(arrayValores);
    }
    
    @Override
    public int pagar() {
        int premio = (super.monto * 36)+ super.monto;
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
       return super.getUniversalCellCode() == numeroSorteado;
    }
    
    @Override
    public String toString() {
        return "Directa";
    }

    @Override
    public List<ItemEstadistica> calcularEstadistica(List<Integer> numerosSorteados) {
        
        List<ItemEstadistica> estadisticaDirecta = new ArrayList();
        int cantRondas = numerosSorteados.size();
        
        for(int numero = 0; numero <=36;numero++)
        {
           int cantVecesNumero = Collections.frequency(numerosSorteados, numero);
           
           if(cantVecesNumero != 0)
           {
              int ocurrencia = Math.round((100 * cantVecesNumero) / cantRondas);
              estadisticaDirecta.add(new ItemEstadistica(Integer.toString(numero),Integer.toString(ocurrencia)));
           }
        }
        
        return estadisticaDirecta;
    }
    
}
