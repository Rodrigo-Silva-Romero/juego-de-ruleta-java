
package dominio.Mesa;

import java.util.List;

public interface EstrategiaTipoEfecto {
    
    public Integer realizarEfecto(List<Integer>numerosSorteados,List<Integer>numerosApuestaDirecta);

    @Override
    public String toString();

     
}
