
package dominio.Mesa;

import domino.Usuarios.Jugador;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class Color extends Apuesta {
    
    private List<Integer> negro = new ArrayList();
    private List<Integer> rojo = new ArrayList();
    

    public Color(Jugador jugador, int monto, int code) {
        super(jugador, monto, code);
        
        Integer[] arrayNegro = {6,2,8,11,4,10,15,24,17,20,13,22,33,26,29,35,28,31};
        this.negro = Arrays.asList(arrayNegro);
        
        Integer[] arrayRojo ={3,9,12,5,1,7,18,21,14,23,16,19,27,30,36,32,25,34};
        this.rojo = Arrays.asList(arrayRojo);
    }
    
    
    public Color() {
        
        Integer[] arrayValores = {43,44};
        super.valoresCodeApuesta = Arrays.asList(arrayValores);
        
        Integer[] arrayNegro = {6,2,8,11,4,10,15,24,17,20,13,22,33,26,29,35,28,31};
        this.negro = Arrays.asList(arrayNegro);
        
        Integer[] arrayRojo ={3,9,12,5,1,7,18,21,14,23,16,19,27,30,36,32,25,34};
        this.rojo = Arrays.asList(arrayRojo);
        
    }

    @Override
    public int pagar() {
            int premio = (super.monto * 2)+ super.monto;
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
        
        if(super.universalCellCode == 43)
        {
            return salioRojo(numeroSorteado);
        }
        
        if(super.universalCellCode == 44)
        {  
            return salioNegro(numeroSorteado);
        }
        
        return false;
    }
    
    private boolean salioNegro(int numero)
    {
        return negro.contains(numero);
    }
    
        private boolean salioRojo(int numero)
    {
        return rojo.contains(numero);
    }
        
    @Override
    public String toString() {
        return "Color";
    }

    @Override
    public List<ItemEstadistica> calcularEstadistica(List<Integer> numerosSorteados) {
        int cantColorNegro = 0;
        int cantColorRojo = 0;
        int cantRondas = numerosSorteados.size();
        
        List<ItemEstadistica> estadisticaColor = new ArrayList();
        
        for(int numSorteado : numerosSorteados)
        {
           if(this.rojo.contains(numSorteado)) cantColorRojo++; 
            
           if(this.negro.contains(numSorteado)) cantColorNegro++;
        }
        
        if(cantColorNegro !=0)
        {
             int ocurrencia = Math.round((100 * cantColorNegro) / cantRondas);
             estadisticaColor.add(new ItemEstadistica("Color Negro",Integer.toString(ocurrencia)));
        }
        
        if(cantColorRojo !=0)
        {
             int ocurrencia = Math.round((100 * cantColorRojo) / cantRondas);
             estadisticaColor.add(new ItemEstadistica("Color Rojo",Integer.toString(ocurrencia)));
        }
        
        return estadisticaColor;

    }


}
