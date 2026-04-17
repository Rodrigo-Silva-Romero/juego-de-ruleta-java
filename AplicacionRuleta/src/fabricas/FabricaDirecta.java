
package fabricas;

import Exceptiones.ExceptionFabricaApuestas;
import dominio.Mesa.Apuesta;
import dominio.Mesa.Directa;
import domino.Usuarios.Jugador;

public class FabricaDirecta implements FabricaApuestas {

    @Override
    public Apuesta crearApuesta(Jugador jugador, int monto, int cellCode) throws ExceptionFabricaApuestas {
        
       if(monto == 0)  throw new ExceptionFabricaApuestas("No se pueden realizar apuestas sin seleccionar un valor de fichas.");
        return new Directa(jugador,monto,cellCode);
    }
    
}
