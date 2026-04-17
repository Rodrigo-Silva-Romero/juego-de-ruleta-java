
package dominio.Mesa;

import java.util.List;
import java.util.Random;


public class EfectoParcialEstrategia implements EstrategiaTipoEfecto {

    @Override
    public Integer realizarEfecto(List<Integer> numerosSorteados,List<Integer> numerosApuestaDirecta) {
        Random random = new Random();
        int numero = 0;
        
        do
        {
          numero = (int)random.nextInt(37);
          
        }while(!validarNumeroSorteado(numero,numerosSorteados));
        
         return numero;
    
    }

    private boolean validarNumeroSorteado(int numero, List<Integer> sorteados) {
        
        boolean correcto = true;
        
        if(sorteados.isEmpty()) return true;
        
            // Si la lista tiene menos de 3 elementos, verifica que el número no esté presente
        if (sorteados.size() < 3) 
        {
            return !sorteados.contains(numero);
        }
        
        if(numero == sorteados.get(sorteados.size()-1)||numero == sorteados.get(sorteados.size()-2)||numero == sorteados.get(sorteados.size()-3))
        {
            correcto = false;
        }
        
        return correcto;
    }

    @Override
    public String toString() {
        return "Aleatorio Parcial";
    }
    
    
   
}
