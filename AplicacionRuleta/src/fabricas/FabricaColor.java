
package fabricas;


import Exceptiones.ExceptionFabricaApuestas;
import dominio.Mesa.Apuesta;
import dominio.Mesa.Color;
import domino.Usuarios.Jugador;

public class FabricaColor implements FabricaApuestas {

    @Override
    public Apuesta crearApuesta(Jugador jugador, int monto, int cellCode)throws ExceptionFabricaApuestas{

        if(monto == 0)  throw new ExceptionFabricaApuestas("No se pueden realizar apuestas sin seleccionar un valor de fichas.");
        return new Color(jugador,monto,cellCode);
  
    }
    
}
