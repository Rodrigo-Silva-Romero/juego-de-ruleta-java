
package dominio.Mesa;

import java.util.List;
import java.util.Random;


public class EfectoCompletoEstrategia implements EstrategiaTipoEfecto {

    @Override
    public Integer realizarEfecto(List<Integer> numerosSorteados,List<Integer> numerosApuestaDirecta) {
        Random random = new Random();
        return (int)random.nextInt(37);
    }

    @Override
    public String toString() {
        return "Aleatorio Completo";
    }
    
    

}
    
    
    

