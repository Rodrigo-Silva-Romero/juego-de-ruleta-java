
package dominio.Mesa;

import java.util.List;
import java.util.Random;

public class EfectoSimuladorEstrategia implements EstrategiaTipoEfecto {

    @Override
    public Integer realizarEfecto(List<Integer> numerosSorteados,List<Integer> numerosApuestaDirecta) {
        
        Random random = new Random();
        int numero = 0;
        
        do
        {
          numero = (int)random.nextInt(37);
          
        }while(!validarNumeroSorteado(numero,numerosApuestaDirecta));
        
         return numero;
    }
    
    private boolean validarNumeroSorteado(int numero, List<Integer> numerosApuestaDirecta) {
        
        if(numerosApuestaDirecta.isEmpty())
        {
            return numero == 0;
        } 
        
        return numerosApuestaDirecta.contains(numero) || numero == 0;
    }

    @Override
    public String toString() {
        return "Simulador";
    }
    
    
    
}
