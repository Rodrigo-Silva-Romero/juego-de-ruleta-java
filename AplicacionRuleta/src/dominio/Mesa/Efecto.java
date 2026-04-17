/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio.Mesa;

import java.util.List;

/**
 *
 * @author rodri
 */
public class Efecto {
    
    private EstrategiaTipoEfecto tipoEfecto;
    
    public Efecto()
    {
        this.tipoEfecto = new EfectoCompletoEstrategia();
    }
    
    public void setEfecto(EstrategiaTipoEfecto e)
    {
        this.tipoEfecto = e;
    }
    
    public Integer realizarEfecto(List<Integer> numerosSorteados,List<Integer> numerosApuestaDirecta) {
        
        return tipoEfecto.realizarEfecto(numerosSorteados, numerosApuestaDirecta);
    }
}
